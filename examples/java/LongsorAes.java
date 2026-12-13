import java.security.GeneralSecurityException;
import java.util.HexFormat;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class LongsorAes {
    static byte[] enkripsiBlok(byte[] blok, byte[] kunci) throws GeneralSecurityException {
        Cipher aes = Cipher.getInstance("AES/ECB/NoPadding"); // ECB hanya untuk 1 blok uji
        aes.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(kunci, "AES"));
        return aes.doFinal(blok);
    }

    // --8<-- [start:dasar]
    /** Salinan data dengan satu bit dibalik (nomor 0 sampai 127). */
    static byte[] balikBit(byte[] data, int nomor) {
        byte[] hasil = data.clone();
        hasil[nomor / 8] ^= (byte) (0x80 >> (nomor % 8));
        return hasil;
    }

    static int bitBeda(byte[] a, byte[] b) {
        int jumlah = 0;
        for (int i = 0; i < a.length; i++) {
            jumlah += Integer.bitCount((a[i] ^ b[i]) & 0xFF);
        }
        return jumlah;
    }
    // --8<-- [end:dasar]

    // --8<-- [start:longsor]
    static double rataRataLongsor(byte[] blok, byte[] kunci, boolean ubahKunci)
            throws GeneralSecurityException {
        byte[] asli = enkripsiBlok(blok, kunci);
        int total = 0;

        for (int i = 0; i < 128; i++) {
            byte[] baru = ubahKunci
                    ? enkripsiBlok(blok, balikBit(kunci, i))
                    : enkripsiBlok(balikBit(blok, i), kunci);
            total += bitBeda(asli, baru);
        }

        return total / 128.0;
    }
    // --8<-- [end:longsor]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        byte[] kunci = HexFormat.of().parseHex("000102030405060708090a0b0c0d0e0f");
        byte[] blok = HexFormat.of().parseHex("00112233445566778899aabbccddeeff");

        System.out.printf("Ubah 1 bit plaintext: %.1f dari 128 bit berubah%n",
                rataRataLongsor(blok, kunci, false));
        System.out.printf("Ubah 1 bit kunci    : %.1f dari 128 bit berubah%n",
                rataRataLongsor(blok, kunci, true));
    }
    // --8<-- [end:utama]
}
