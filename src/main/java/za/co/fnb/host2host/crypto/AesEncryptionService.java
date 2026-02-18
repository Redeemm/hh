package za.co.fnb.host2host.crypto;

import org.springframework.beans.factory.annotation.Value;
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
 * <p>A fixed IV (loaded from {@code encryption.aes.iv}) is used for every
 * encryption and decryption call. The same plaintext always produces the
 * same ciphertext with this configuration.
 */
@Component
public class AesEncryptionService {

    private static final String ALGORITHM = "AES/GCM/NoPadding";
    private static final int IV_LENGTH_BYTES = 12;
    private static final int TAG_LENGTH_BITS = 128;

    private final SecretKeySpec secretKey;
    private final byte[] iv;

    public AesEncryptionService(
            @Value("${encryption.aes.secret-key}") String base64Key,
            @Value("${encryption.aes.iv}") String base64Iv) {

        byte[] keyBytes = Base64.getDecoder().decode(base64Key);
        if (keyBytes.length != 32) {
            throw new IllegalArgumentException(
                    "AES-256 requires a 32-byte key; the configured key decoded to " + keyBytes.length + " bytes.");
        }

        byte[] ivBytes = Base64.getDecoder().decode(base64Iv);
        if (ivBytes.length != IV_LENGTH_BYTES) {
            throw new IllegalArgumentException(
                    "GCM IV must be exactly 12 bytes; the configured IV decoded to " + ivBytes.length + " bytes.");
        }

        this.secretKey = new SecretKeySpec(keyBytes, "AES");
        this.iv = ivBytes;
    }

    public String encrypt(String plaintext) {
        try {
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, new GCMParameterSpec(TAG_LENGTH_BITS, iv));

            byte[] ciphertext = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));

            return Base64.getEncoder().encodeToString(ciphertext);
        } catch (GeneralSecurityException e) {
            throw new RuntimeException("Encryption failed", e);
        }
    }

    public String decrypt(String encryptedBase64) {
        try {
            byte[] ciphertext = Base64.getDecoder().decode(encryptedBase64);

            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, secretKey, new GCMParameterSpec(TAG_LENGTH_BITS, iv));

            return new String(cipher.doFinal(ciphertext), StandardCharsets.UTF_8);
        } catch (GeneralSecurityException e) {
            throw new RuntimeException("Decryption failed", e);
        }
    }
}
