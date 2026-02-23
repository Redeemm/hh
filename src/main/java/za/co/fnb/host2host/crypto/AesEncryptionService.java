package za.co.fnb.host2host.crypto;

import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Base64;

/**
 * AES-256-GCM encryption service.
 *
 * <p>Stored format: Base64( ciphertext || GCM auth tag [16 bytes] )
 *
 * <p>The key and IV are supplied per call, allowing callers to use
 * independent key/IV pairs for different types of secrets (e.g. passwords
 * vs API keys).
 */
@Component
public class AesEncryptionService {

    private static final String ALGORITHM = "AES/GCM/NoPadding";
    private static final int IV_LENGTH_BYTES = 12;
    private static final int TAG_LENGTH_BITS = 128;

    public String encrypt(String plaintext, String base64Key, String base64Iv) {
        try {
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, toSecretKey(base64Key), toGcmSpec(base64Iv));
            byte[] ciphertext = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(ciphertext);
        } catch (GeneralSecurityException e) {
            throw new RuntimeException("Encryption failed", e);
        }
    }

    public String decrypt(String encryptedBase64, String base64Key, String base64Iv) {
        try {
            byte[] ciphertext = Base64.getDecoder().decode(encryptedBase64);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, toSecretKey(base64Key), toGcmSpec(base64Iv));
            return new String(cipher.doFinal(ciphertext), StandardCharsets.UTF_8);
        } catch (GeneralSecurityException e) {
            throw new RuntimeException("Decryption failed", e);
        }
    }

    private SecretKeySpec toSecretKey(String base64Key) {
        byte[] keyBytes = Base64.getDecoder().decode(base64Key);
        if (keyBytes.length < 32) {
            throw new IllegalArgumentException(
                    "AES-256 requires at least 32-byte key; provided key decoded to " + keyBytes.length + " bytes.");
        }
        return new SecretKeySpec(keyBytes, "AES");
    }

    private GCMParameterSpec toGcmSpec(String base64Iv) {
        byte[] ivBytes = Base64.getDecoder().decode(base64Iv);
        if (ivBytes.length < IV_LENGTH_BYTES) {
            throw new IllegalArgumentException(
                    "GCM IV must be at least "+IV_LENGTH_BYTES+" bytes; provided IV decoded to " + ivBytes.length + " bytes.");
        }
        return new GCMParameterSpec(TAG_LENGTH_BITS, ivBytes);
    }
}