import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class HashDasar {
    static final String[] ALGORITMA = {"MD5", "SHA-1", "SHA-256", "SHA-512", "SHA3-256"};

    // --8<-- [start:hash]
    /** Hash sebuah teks, hasilnya dalam heksadesimal. */
    static String sidik(String pesan, String algoritma) throws NoSuchAlgorithmException {
        byte[] hasil = MessageDigest.getInstance(algoritma)
                .digest(pesan.getBytes(StandardCharsets.UTF_8));
        return HexFormat.of().formatHex(hasil); // nol di depan tetap ada
    }
    // --8<-- [end:hash]

    // --8<-- [start:longsor]
    /** Banyaknya bit yang berbeda antara dua digest heksadesimal. */
    static int bitBerbeda(String a, String b) {
        return new BigInteger(a, 16).xor(new BigInteger(b, 16)).bitCount();
    }
    // --8<-- [end:longsor]

    // --8<-- [start:utama]
    public static void main(String[] args) throws NoSuchAlgorithmException {
        System.out.println("1. Panjang keluaran selalu tetap");
        for (String nama : ALGORITMA) {
            String hasil = sidik("Halo Dunia!", nama);
            System.out.printf("   %-8s: %3d bit  %s...%n",
                    nama, hasil.length() * 4, hasil.substring(0, 32));
        }

        System.out.println("2. Deterministik: "
                + sidik("Halo Dunia!", "SHA-256").equals(sidik("Halo Dunia!", "SHA-256")));

        System.out.println("3. Efek longsor");
        String a = sidik("Halo Dunia!", "SHA-256");
        String b = sidik("Halo Dunia", "SHA-256");
        System.out.println("   " + a);
        System.out.println("   " + b);
        System.out.println("   Bit berbeda: " + bitBerbeda(a, b) + " dari 256");
    }
    // --8<-- [end:utama]
}
