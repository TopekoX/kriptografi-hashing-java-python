import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;

public class RsaDasar {
    static final SecureRandom ACAK = new SecureRandom();

    /** Pasangan eksponen dan modulus. */
    record Kunci(BigInteger pangkat, BigInteger n) { }

    record Pasangan(Kunci publik, Kunci privat) { }

    // --8<-- [start:kunci]
    static Pasangan buatKunci(int bit) {
        BigInteger e = BigInteger.valueOf(65537);
        BigInteger p, q, phi;
        do {
            p = BigInteger.probablePrime(bit / 2, ACAK);
            q = BigInteger.probablePrime(bit / 2, ACAK);
            phi = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
        } while (p.equals(q) || p.multiply(q).bitLength() != bit
                || !e.gcd(phi).equals(BigInteger.ONE));

        BigInteger n = p.multiply(q);
        return new Pasangan(new Kunci(e, n), new Kunci(e.modInverse(phi), n));
    }
    // --8<-- [end:kunci]

    // --8<-- [start:enkripsi]
    static BigInteger enkripsi(String pesan, Kunci publik) {
        // signum 1: byte dibaca sebagai bilangan positif
        BigInteger m = new BigInteger(1, pesan.getBytes(StandardCharsets.UTF_8));
        if (m.compareTo(publik.n()) >= 0) {
            throw new IllegalArgumentException("Pesan terlalu panjang untuk kunci ini");
        }
        return m.modPow(publik.pangkat(), publik.n());
    }

    static String dekripsi(BigInteger c, Kunci privat) {
        byte[] data = c.modPow(privat.pangkat(), privat.n()).toByteArray();
        // toByteArray bisa menambahkan byte nol di depan sebagai tanda positif
        int awal = data[0] == 0 ? 1 : 0;
        return new String(data, awal, data.length - awal, StandardCharsets.UTF_8);
    }
    // --8<-- [end:enkripsi]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        // Contoh kecil yang bisa dihitung ulang dengan tangan
        BigInteger n = BigInteger.valueOf(2773);
        Kunci kecil = new Kunci(BigInteger.valueOf(17), n);
        BigInteger c = enkripsi("H", kecil);
        System.out.println("Kecil: 'H' = " + (int) 'H' + " -> c = " + c + " -> "
                + dekripsi(c, new Kunci(BigInteger.valueOf(157), n)));

        Pasangan kunci = buatKunci(2048);
        String pesan = "Rapat pukul tujuh di ruang biasa";
        c = enkripsi(pesan, kunci.publik());
        System.out.println("Panjang n (bit): " + kunci.publik().n().bitLength());
        System.out.println("Hasil dekripsi : " + dekripsi(c, kunci.privat()));
        System.out.println("Deterministik  : " + enkripsi(pesan, kunci.publik()).equals(c));
    }
    // --8<-- [end:utama]
}
