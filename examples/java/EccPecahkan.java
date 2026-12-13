import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

public class EccPecahkan {
    static BigInteger hex(String s) {
        return new BigInteger(s, 16);
    }

    // Kurva NIST P-256
    static final BigInteger P =
            hex("ffffffff00000001000000000000000000000000ffffffffffffffffffffffff");
    static final BigInteger N =
            hex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
    static final Ecc.Titik G = new Ecc.Titik(
            hex("6b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"),
            hex("4fe342e2fe1a7f9b8ee7eb4a7c0f9e162bce33576b315ececbb6406837bf51f5"));
    static final Ecc.Kurva KURVA = new Ecc.Kurva(P, BigInteger.valueOf(-3),
            hex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), G, N);

    record Tanda(BigInteger r, BigInteger s) { }

    record Hasil(long d, long langkah) { }

    static BigInteger angkaHash(String pesan) throws NoSuchAlgorithmException {
        byte[] sidik = MessageDigest.getInstance("SHA-256")
                .digest(pesan.getBytes(StandardCharsets.UTF_8));
        return new BigInteger(1, sidik);
    }

    // --8<-- [start:bsgs]
    /** Cari d < 2^bit dengan Q = dG. */
    static Hasil babyGiant(Ecc.Titik q, int bit) {
        long m = 1L << (bit / 2);
        Map<Ecc.Titik, Long> tabel = new HashMap<>();
        Ecc.Titik titik = null;
        for (long j = 0; j < m; j++) {      // langkah bayi: jG
            tabel.put(titik, j);
            titik = KURVA.tambah(titik, G);
        }

        Ecc.Titik lompat = new Ecc.Titik(titik.x(), P.subtract(titik.y())); // -mG
        titik = q;
        for (long i = 0; i < m; i++) {      // langkah raksasa: Q - imG
            Long j = tabel.get(titik);
            if (j != null) {
                return new Hasil(i * m + j, m + i + 1);
            }
            titik = KURVA.tambah(titik, lompat);
        }
        return null;
    }
    // --8<-- [end:bsgs]

    /** Sengaja menerima k dari luar, untuk memperagakan kesalahan. */
    static Tanda tandaDenganK(String pesan, BigInteger d, BigInteger k)
            throws NoSuchAlgorithmException {
        BigInteger r = KURVA.kali(k, G).x().mod(N);
        BigInteger s = k.modInverse(N).multiply(angkaHash(pesan).add(r.multiply(d))).mod(N);
        return new Tanda(r, s);
    }

    // --8<-- [start:privat]
    /** Jika k diketahui: d = (sk - z) / r. */
    static BigInteger privatDariK(String pesan, Tanda t, BigInteger k)
            throws NoSuchAlgorithmException {
        return t.s().multiply(k).subtract(angkaHash(pesan))
                .multiply(t.r().modInverse(N)).mod(N);
    }
    // --8<-- [end:privat]

    // --8<-- [start:ulang]
    /** Dua tanda tangan dengan r sama berarti k sama. */
    static BigInteger pecahkanKUlang(String pesan1, Tanda t1, String pesan2, Tanda t2)
            throws NoSuchAlgorithmException {
        if (!t1.r().equals(t2.r())) {
            throw new IllegalArgumentException("k berbeda");
        }
        BigInteger k = angkaHash(pesan1).subtract(angkaHash(pesan2))
                .multiply(t1.s().subtract(t2.s()).mod(N).modInverse(N)).mod(N);
        return privatDariK(pesan1, t1, k);
    }
    // --8<-- [end:ulang]

    // --8<-- [start:tebak]
    /** k diambil dari rentang sempit: coba satu per satu. Hasil: k, atau -1. */
    static long pecahkanKLemah(Tanda t, long batas) {
        Ecc.Titik titik = null;
        for (long k = 1; k < batas; k++) {
            titik = KURVA.tambah(titik, G); // titik = kG
            if (titik.x().mod(N).equals(t.r())) {
                return k;
            }
        }
        return -1;
    }
    // --8<-- [end:tebak]

    // --8<-- [start:utama]
    public static void main(String[] args) throws NoSuchAlgorithmException {
        System.out.println("1. Kunci privat terlalu kecil");
        for (int bit : new int[] {20, 24, 28, 32}) {
            long d = 3 * (1L << (bit - 2)) + 12345;
            Hasil h = babyGiant(KURVA.kali(BigInteger.valueOf(d), G), bit);
            System.out.println("   " + bit + " bit: " + h.langkah()
                    + " langkah, ketemu: " + (h.d() == d));
        }

        BigInteger d = hex("C0FFEE0123456789ABCDEF"); // kunci privat korban
        Ecc.Titik q = KURVA.kali(d, G);

        System.out.println("2. Nilai k dipakai dua kali");
        String m1 = "Bayar Bob 50 ribu";
        String m2 = "Bayar Carol 20 ribu";
        BigInteger k = new BigInteger("123456789012345678901234567890");
        BigInteger hasil = pecahkanKUlang(m1, tandaDenganK(m1, d, k),
                                          m2, tandaDenganK(m2, d, k));
        System.out.println("   Kunci privat bocor: "
                + (hasil.equals(d) && KURVA.kali(hasil, G).equals(q)));

        System.out.println("3. Nilai k bisa ditebak");
        Tanda t = tandaDenganK(m1, d, BigInteger.valueOf(7777));
        long tebakan = pecahkanKLemah(t, 100_000);
        hasil = privatDariK(m1, t, BigInteger.valueOf(tebakan));
        System.out.println("   k = " + tebakan + ", kunci privat bocor: " + hasil.equals(d));
    }
    // --8<-- [end:utama]
}
