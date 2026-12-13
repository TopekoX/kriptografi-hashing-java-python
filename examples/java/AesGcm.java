import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class AesGcm {
    // --8<-- [start:kunci]
    /** Turunkan kunci 256 bit dari kata sandi (PBKDF2). */
    static SecretKey kunciDariSandi(char[] sandi, byte[] salt) throws GeneralSecurityException {
        PBEKeySpec spec = new PBEKeySpec(sandi, salt, 600_000, 256);
        byte[] bahan = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                .generateSecret(spec)
                .getEncoded();
        return new SecretKeySpec(bahan, "AES");
    }
    // --8<-- [end:kunci]

    // --8<-- [start:gcm]
    static byte[] proses(int mode, byte[] data, SecretKey kunci, byte[] iv)
            throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(mode, kunci, new GCMParameterSpec(128, iv)); // tag 128 bit
        return cipher.doFinal(data);
    }
    // --8<-- [end:gcm]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        SecureRandom acak = new SecureRandom();
        byte[] salt = new byte[16];
        byte[] iv = new byte[12]; // GCM: 12 byte, jangan pernah diulang untuk kunci yang sama
        acak.nextBytes(salt);
        acak.nextBytes(iv);

        SecretKey kunci = kunciDariSandi("kata sandi contoh".toCharArray(), salt);
        byte[] pesan = "Bayar Rp100".getBytes(StandardCharsets.UTF_8);

        byte[] sandi = proses(Cipher.ENCRYPT_MODE, pesan, kunci, iv);
        System.out.println("Panjang pesan     : " + pesan.length);
        System.out.println("Panjang ciphertext: " + sandi.length + " (termasuk tag 16 byte)");
        System.out.println("Dekripsi          : "
                + new String(proses(Cipher.DECRYPT_MODE, sandi, kunci, iv), StandardCharsets.UTF_8));

        sandi[0] ^= 1; // ubah satu bit
        try {
            proses(Cipher.DECRYPT_MODE, sandi, kunci, iv);
        } catch (AEADBadTagException e) {
            System.out.println("Setelah diubah    : ditolak");
        }
    }
    // --8<-- [end:utama]
}
