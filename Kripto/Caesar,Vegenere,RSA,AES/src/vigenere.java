public class vigenere {

    private String formatKey(String text, String key) {
        StringBuilder newKey = new StringBuilder();
        key = key.toUpperCase();
        for (int i = 0, j = 0; i < text.length(); i++) {
            if (Character.isLetter(text.charAt(i))) {
                newKey.append(key.charAt(j % key.length()));
                j++;
            } else {
                newKey.append(text.charAt(i));
            }
        }
        return newKey.toString();
    }

    public String encrypt(String plaintext, String key) {
        String formattedKey = formatKey(plaintext, key);
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < plaintext.length(); i++) {
            char p = plaintext.charAt(i);
            char k = formattedKey.charAt(i);
            if (Character.isLetter(p)) {
                char base = Character.isUpperCase(p) ? 'A' : 'a';
                int shift = Character.toUpperCase(k) - 'A';
                result.append((char) ((p - base + shift) % 26 + base));
            } else {
                result.append(p);
            }
        }
        return result.toString();
    }

    public String decrypt(String ciphertext, String key) {
        String formattedKey = formatKey(ciphertext, key);
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < ciphertext.length(); i++) {
            char c = ciphertext.charAt(i);
            char k = formattedKey.charAt(i);
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                int shift = Character.toUpperCase(k) - 'A';
                result.append((char) ((c - base - shift + 26) % 26 + base));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}
