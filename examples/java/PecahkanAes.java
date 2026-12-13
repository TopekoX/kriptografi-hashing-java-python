import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class PecahkanAes {
    // --8<-- [start:cari]
    /** Cari 12 bit terakhir kunci. Hasil: nomor percobaan, atau -1. */
    static int cariKunci(byte[] kunci, byte[] plaintext, byte[] ciphertext)
            throws GeneralSecurityException {
        Cipher aes = Cipher.getInstance("AES/ECB/NoPadding");
        int atas = kunci[14] & 0xF0;

        for (int nilai = 0; nilai < 4096; nilai++) {
            kunci[14] = (byte) (atas | (nilai >> 8));
            kunci[15] = (byte) nilai;

            aes.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(kunci, "AES"));
            if (Arrays.equals(aes.doFinal(plaintext), ciphertext)) {
                return nilai + 1;
            }
        }
        return -1;
    }
    // --8<-- [end:cari]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        byte[] rahasia = "kunci-rahasia-AB".getBytes(StandardCharsets.US_ASCII);
        byte[] plaintext = "PESAN-0000000001".getBytes(StandardCharsets.US_ASCII);

        Cipher aes = Cipher.getInstance("AES/ECB/NoPadding");
        aes.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(rahasia, "AES"));
        byte[] ciphertext = aes.doFinal(plaintext);

        // Penyerang tahu 14 byte pertama dan 4 bit atas byte ke-15
        byte[] tebakan = rahasia.clone();
        tebakan[14] &= (byte) 0xF0;
        tebakan[15] = 0;

        long mulai = System.nanoTime();
        int percobaan = cariKunci(tebakan, plaintext, ciphertext);
        double lama = (System.nanoTime() - mulai) / 1e9;

        System.out.println("Kunci ditemukan: " + new String(tebakan, StandardCharsets.US_ASCII));
        System.out.println("Percobaan      : " + percobaan);

        double laju = percobaan / lama;
        double tahun = Math.pow(2, 128) / laju / (3600 * 24 * 365);
        System.out.printf("Laju           : %.0f kunci/detik%n", laju);
        System.out.printf("Seluruh 2^128  : %.1e tahun%n", tahun);
    }
    // --8<-- [end:utama]
}
