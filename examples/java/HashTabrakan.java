import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class HashTabrakan {
    record Hasil(String pesanA, String pesanB, int percobaan) { }

    // --8<-- [start:potong]
    /** SHA-256 yang hanya diambil `bit` bit pertamanya (maksimal 63). */
    static long potongan(String pesan, int bit) throws NoSuchAlgorithmException {
        byte[] penuh = MessageDigest.getInstance("SHA-256")
                .digest(pesan.getBytes(StandardCharsets.UTF_8));
        return ByteBuffer.wrap(penuh).getLong() >>> (64 - bit);
    }
    // --8<-- [end:potong]

    // --8<-- [start:tabrakan]
    /** Cari DUA pesan apa saja dengan hash sama (serangan ulang tahun). */
    static Hasil cariTabrakan(int bit) throws NoSuchAlgorithmException {
        Map<Long, String> pernah = new HashMap<>();
        for (int i = 0; ; i++) {
            String pesan = "pesan-" + i;
            String lama = pernah.put(potongan(pesan, bit), pesan);
            if (lama != null) {
                return new Hasil(lama, pesan, i + 1);
            }
        }
    }
    // --8<-- [end:tabrakan]

    // --8<-- [start:kedua]
    /** Cari pesan lain yang hash-nya sama dengan pesan TERTENTU. */
    static Hasil cariPesanKedua(String asli, int bit) throws NoSuchAlgorithmException {
        long target = potongan(asli, bit);
        for (int i = 0; ; i++) {
            String pesan = "pesan-" + i;
            if (!pesan.equals(asli) && potongan(pesan, bit) == target) {
                return new Hasil(asli, pesan, i + 1);
            }
        }
    }
    // --8<-- [end:kedua]

    // --8<-- [start:peluang]
    static double peluangSama(int orang, int hari) {
        double tidakSama = 1.0;
        for (int i = 0; i < orang; i++) {
            tidakSama *= (double) (hari - i) / hari;
        }
        return 1 - tidakSama;
    }
    // --8<-- [end:peluang]

    // --8<-- [start:utama]
    public static void main(String[] args) throws NoSuchAlgorithmException {
        System.out.println("1. Paradoks ulang tahun");
        for (int orang : new int[] {10, 23, 50, 70}) {
            System.out.printf(Locale.US, "   %d orang: %.1f%%%n",
                    orang, peluangSama(orang, 365) * 100);
        }

        System.out.println("2. Tabrakan (dua pesan bebas)");
        for (int bit : new int[] {16, 24, 32, 40}) {
            Hasil h = cariTabrakan(bit);
            System.out.println("   " + bit + " bit: " + h.percobaan() + " percobaan  ("
                    + h.pesanA() + " = " + h.pesanB() + ")");
        }

        System.out.println("3. Pesan kedua (satu pesan sudah ditentukan)");
        for (int bit : new int[] {12, 16, 20}) {
            Hasil h = cariPesanKedua("Saya berutang 50 ribu", bit);
            System.out.println("   " + bit + " bit: " + h.percobaan()
                    + " percobaan  (" + h.pesanB() + ")");
        }
    }
    // --8<-- [end:utama]
}
