import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

public class AesCipher {
    // --8<-- [start:kunci]
    private static final String TRANSFORMASI = "AES/CBC/PKCS5Padding";
    private final SecureRandom acak = new SecureRandom();

    public static SecretKey buatKunci() throws GeneralSecurityException {
        KeyGenerator pembangkit = KeyGenerator.getInstance("AES");
        pembangkit.init(256); // 128, 192, atau 256 bit
        return pembangkit.generateKey();
    }
    // --8<-- [end:kunci]

    // --8<-- [start:enkripsi]
    /** Hasil: Base64 dari IV (16 byte) diikuti ciphertext. */
    public String enkripsi(String pesan, SecretKey kunci) throws GeneralSecurityException {
        byte[] iv = new byte[16];
        acak.nextBytes(iv); // IV baru untuk setiap pesan

        Cipher cipher = Cipher.getInstance(TRANSFORMASI);
        cipher.init(Cipher.ENCRYPT_MODE, kunci, new IvParameterSpec(iv));
        byte[] sandi = cipher.doFinal(pesan.getBytes(StandardCharsets.UTF_8));

        byte[] gabung = new byte[iv.length + sandi.length];
        System.arraycopy(iv, 0, gabung, 0, iv.length);
        System.arraycopy(sandi, 0, gabung, iv.length, sandi.length);
        return Base64.getEncoder().encodeToString(gabung);
    }
    // --8<-- [end:enkripsi]

    // --8<-- [start:dekripsi]
    public String dekripsi(String teks, SecretKey kunci) throws GeneralSecurityException {
        byte[] gabung = Base64.getDecoder().decode(teks);

        Cipher cipher = Cipher.getInstance(TRANSFORMASI);
        cipher.init(Cipher.DECRYPT_MODE, kunci, new IvParameterSpec(gabung, 0, 16));
        byte[] asli = cipher.doFinal(gabung, 16, gabung.length - 16);

        return new String(asli, StandardCharsets.UTF_8);
    }
    // --8<-- [end:dekripsi]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        SecretKey kunci = buatKunci();
        AesCipher aes = new AesCipher();

        String sandi = aes.enkripsi("Keamanan itu penting", kunci);

        System.out.println("Kunci     : " + Base64.getEncoder().encodeToString(kunci.getEncoded()));
        System.out.println("Ciphertext: " + sandi);
        System.out.println("Dekripsi  : " + aes.dekripsi(sandi, kunci));
    }
    // --8<-- [end:utama]
}
