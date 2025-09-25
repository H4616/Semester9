
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.Cipher;

public class rsa {
    
    //Method Generate Key Pair RSA
    public static KeyPair generateKeyPairRSA() throws Exception {
        KeyPairGenerator keyGenerator = KeyPairGenerator.getInstance("RSA");
        keyGenerator.initialize(2048);
        return keyGenerator.generateKeyPair();
    }

    //Method Enkripsi RSA
    public static byte [] encriptRSA( String plaintext, PublicKey publickey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publickey);
        return cipher.doFinal(plaintext.getBytes());
    }    

    //Method Dekripsi RSA
    public static String decriptRSA(byte[] ciphertext, PrivateKey privateKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] decryptedChiperText = cipher.doFinal(ciphertext);
        return new String(decryptedChiperText);
    }

}