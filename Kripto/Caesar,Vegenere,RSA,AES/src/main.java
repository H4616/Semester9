import java.security.KeyPair;
import java.util.Base64;
import java.util.Scanner;

public class main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        caesar caesar = new caesar();
        vigenere vigenere = new vigenere();
        rsa rsa = new rsa();
        aes aes = new aes();

        // ✅ Generate RSA key sekali di awal
        KeyPair rsaPair = rsa.generateKeyPairRSA();

        // ✅ Generate AES key sekali di awal (16 byte untuk AES-128)
        String aesKey = aes.generateKeyAES(128);

        while (true) {
            System.out.println("\n=== MENU KRIPTOGRAFI ===");
            System.out.println("1. Caesar Cipher");
            System.out.println("2. Vigenere Cipher");
            System.out.println("3. RSA");
            System.out.println("4. AES");
            System.out.println("5. Super Enkripsi (Caesar + Vigenere + RSA + AES)");
            System.out.println("0. Keluar");
            System.out.print("Pilih algoritma: ");
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // buang newline

            if (pilihan == 0) {
                System.out.println("Keluar...");
                break;
            }

            switch (pilihan) {
                case 1: // Caesar
                    System.out.print("Masukkan teks: ");
                    String textCaesar = scanner.nextLine();
                    System.out.print("Masukkan key (angka): ");
                    String keyCaesar = scanner.nextLine();
                    System.out.println("1. Enkripsi");
                    System.out.println("2. Dekripsi");
                    int modeCaesar = scanner.nextInt(); scanner.nextLine();
                    if (modeCaesar == 1) // Enkripsi
                        System.out.println("Hasil Enkripsi: " + caesar.encrypt(textCaesar, keyCaesar));
                    else
                        System.out.println("Hasil Dekripsi: " + caesar.decrypt(textCaesar, keyCaesar));
                    break;

                case 2: // Vigenere
                    System.out.print("Masukkan teks: ");
                    String textVigenere = scanner.nextLine();
                    System.out.print("Masukkan key (huruf): ");
                    String keyVigenere = scanner.nextLine();
                    System.out.println("1. Enkripsi");
                    System.out.println("2. Dekripsi");
                    int modeVigenere = scanner.nextInt(); scanner.nextLine();
                    if (modeVigenere == 1)
                        System.out.println("Hasil Enkripsi: " + vigenere.encrypt(textVigenere, keyVigenere));
                    else
                        System.out.println("Hasil Dekripsi: " + vigenere.decrypt(textVigenere, keyVigenere));
                    break;

                case 3: // RSA
                    System.out.print("Masukkan teks: ");
                    String textRSA = scanner.nextLine();
                    System.out.println("1. Enkripsi");
                    System.out.println("2. Dekripsi (gunakan hasil enkripsi di atas)");
                    int modeRSA = scanner.nextInt(); scanner.nextLine();
                    if (modeRSA == 1) {
                        byte[] encrypted = rsa.encriptRSA(textRSA, rsaPair.getPublic());
                        String cipherText = Base64.getEncoder().encodeToString(encrypted);
                        System.out.println("Hasil Enkripsi (Base64): " + cipherText);
                    } else {
                        System.out.print("Masukkan ciphertext (Base64): ");
                        String cipherInput = scanner.nextLine();
                        byte[] decoded = Base64.getDecoder().decode(cipherInput);
                        String decrypted = rsa.decriptRSA(decoded, rsaPair.getPrivate());
                        System.out.println("Hasil Dekripsi: " + decrypted);
                    }
                    break;

                case 4: // AES
                    System.out.print("Masukkan teks: ");
                    String textAES = scanner.nextLine();
                    System.out.println("1. Enkripsi");
                    System.out.println("2. Dekripsi");
                    int modeAES = scanner.nextInt(); scanner.nextLine();
                    if (modeAES == 1) {
                        String encrypted = aes.encryptAES(textAES, aesKey);
                        System.out.println("Hasil Enkripsi (Base64): " + encrypted);
                    } else {
                        System.out.print("Masukkan ciphertext (Base64): ");
                        String cipherA = scanner.nextLine();
                        String decrypted = aes.decryptAES(cipherA, aesKey);
                        System.out.println("Hasil Dekripsi: " + decrypted);
                    }
                    break;
                
                case 5: //Super Enkripsi Caesar + Vigenere + RSA + AES
                    System.out.print("Masukkan teks: ");
                    String textSuper = scanner.nextLine();
                    System.out.print("Masukkan key Caesar (angka): ");
                    String keyCaesarSuper = scanner.nextLine();
                    System.out.print("Masukkan key Vigenere (huruf): ");
                    String keyVigenereSuper = scanner.nextLine();

                    // Enkripsi berlapis
                    String step1 = caesar.encrypt(textSuper, keyCaesarSuper);
                    String step2 = vigenere.encrypt(step1, keyVigenereSuper);
                    byte[] step3Bytes = rsa.encriptRSA(step2, rsaPair.getPublic());
                    String step3 = Base64.getEncoder().encodeToString(step3Bytes);
                    String finalCiphertext = aes.encryptAES(step3, aesKey);

                    System.out.println("Hasil Enkripsi Berlapis (Base64): " + finalCiphertext);

                    // Dekripsi berlapis
                    String stepAesDecrypted = aes.decryptAES(finalCiphertext, aesKey);
                    byte[] stepRsaDecryptedBytes = Base64.getDecoder().decode(stepAesDecrypted);
                    String stepRsaDecrypted = rsa.decriptRSA(stepRsaDecryptedBytes, rsaPair.getPrivate());
                    String stepVigenereDecrypted = vigenere.decrypt(stepRsaDecrypted, keyVigenereSuper);
                    String finalPlaintext = caesar.decrypt(stepVigenereDecrypted, keyCaesarSuper);

                    System.out.println("Hasil Dekripsi Berlapis: " + finalPlaintext);
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }

        scanner.close();
    }
}
