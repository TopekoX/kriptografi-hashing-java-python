import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class PecahkanDes {
    static byte[] enkripsiBlok(byte[] blok, byte[] kunci) throws GeneralSecurityException {
        Cipher des = Cipher.getInstance("DES/ECB/NoPadding");
        des.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(kunci, "DES"));
        return des.doFinal(blok);
    }

    // --8<-- [start:cari]
    /** Cari 2 byte terakhir kunci. Hasil: nomor percobaan, atau -1. */
    static int cariKunci(byte[] kunci, byte[] plaintext, byte[] ciphertext)
            throws GeneralSecurityException {
        for (int a = 0; a < 128; a++) {
            for (int b = 0; b < 128; b++) {
                // Geser 1 bit: bit paling kanan (parity) tidak dipakai DES
                kunci[6] = (byte) (a << 1);
                kunci[7] = (byte) (b << 1);

                if (Arrays.equals(enkripsiBlok(plaintext, kunci), ciphertext)) {
                    return a * 128 + b + 1;
                }
            }
        }
        return -1;
    }
    // --8<-- [end:cari]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        byte[] rahasia = "KUNCI-XZ".getBytes(StandardCharsets.US_ASCII);
        byte[] plaintext = "PESAN-01".getBytes(StandardCharsets.US_ASCII);
        byte[] ciphertext = enkripsiBlok(plaintext, rahasia);

        // Penyerang hanya tahu "KUNCI-"
        byte[] tebakan = "KUNCI-\0\0".getBytes(StandardCharsets.US_ASCII);

        long mulai = System.nanoTime();
        int percobaan = cariKunci(tebakan, plaintext, ciphertext);
        double lama = (System.nanoTime() - mulai) / 1e9;

        System.out.println("Kunci ditemukan : " + new String(tebakan, StandardCharsets.US_ASCII));
        System.out.println("Percobaan       : " + percobaan);
        System.out.println("Sama dengan asli: " + Arrays.equals(tebakan, rahasia));

        double laju = percobaan / lama;
        double tahun = Math.pow(2, 56) / laju / (3600 * 24 * 365);
        System.out.printf("Laju            : %.0f kunci/detik%n", laju);
        System.out.printf("Seluruh 2^56    : %.0f tahun%n", tahun);
    }
    // --8<-- [end:utama]
}
