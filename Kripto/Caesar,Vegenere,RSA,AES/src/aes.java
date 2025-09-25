import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class aes {

    // Fungsi enkripsi (tidak diubah)
    public static String encryptAES(String text, String key) throws Exception {
        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        return Base64.getEncoder().encodeToString(cipher.doFinal(text.getBytes("UTF-8")));
    }

    // Fungsi dekripsi (tidak diubah)
    public static String decryptAES(String encrypted, String key) throws Exception {
        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decoded = Base64.getDecoder().decode(encrypted);
        return new String(cipher.doFinal(decoded));
    }

    // ✅ Fungsi untuk generate key AES otomatis
    public static String generateKeyAES(int keySize) throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES"); // keySize bisa 128, 192, atau 256
        keyGen.init(keySize);
        SecretKey secretKey = keyGen.generateKey();
        byte[] rawKey = secretKey.getEncoded();
        return Base64.getEncoder().encodeToString(secretKey.getEncoded());// return key sebagai Base64 agar bisa disimpan dalam bentuk String
    }
}
