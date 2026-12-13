import java.math.BigInteger;
import java.nio.charset.StandardCharsets;

public class RsaPecahkan {
    static BigInteger prima(long pengali, int geser) {
        return BigInteger.valueOf(pengali).shiftLeft(geser).nextProbablePrime();
    }

    record Hasil(BigInteger faktor, long langkah) { }

    // --8<-- [start:rho]
    static BigInteger maju(BigInteger x, BigInteger c, BigInteger n) {
        return x.multiply(x).add(c).mod(n);
    }

    /** Faktor dan jumlah langkah. Untuk n ganjil dan komposit. */
    static Hasil pollardRho(BigInteger n) {
        BigInteger c = BigInteger.ONE;
        while (true) {
            BigInteger x = BigInteger.TWO;
            BigInteger y = BigInteger.TWO;
            BigInteger d = BigInteger.ONE;
            long langkah = 0;
            while (d.equals(BigInteger.ONE)) {
                x = maju(x, c, n);             // maju satu langkah
                y = maju(maju(y, c, n), c, n); // maju dua langkah
                d = x.subtract(y).gcd(n);
                langkah++;
            }
            if (!d.equals(n)) {
                return new Hasil(d, langkah);
            }
            c = c.add(BigInteger.ONE);         // gagal, coba deret lain
        }
    }
    // --8<-- [end:rho]

    // --8<-- [start:fermat]
    /** Cari a, b dengan n = a^2 - b^2. Hasil: {p, q, langkah} atau null. */
    static BigInteger[] faktorFermat(BigInteger n, int batas) {
        BigInteger a = n.sqrt();
        if (a.multiply(a).compareTo(n) < 0) {
            a = a.add(BigInteger.ONE);
        }
        for (int langkah = 1; langkah <= batas; langkah++) {
            BigInteger kuadrat = a.multiply(a).subtract(n);
            BigInteger b = kuadrat.sqrt();
            if (b.multiply(b).equals(kuadrat)) {
                return new BigInteger[] {a.subtract(b), a.add(b), BigInteger.valueOf(langkah)};
            }
            a = a.add(BigInteger.ONE);
        }
        return null;
    }
    // --8<-- [end:fermat]

    // --8<-- [start:privat]
    /** Begitu p dan q diketahui, d langsung bisa dihitung. */
    static BigInteger kunciPrivat(BigInteger p, BigInteger q, BigInteger e) {
        return e.modInverse(p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE)));
    }
    // --8<-- [end:privat]

    // --8<-- [start:akar]
    static BigInteger akarPangkatTiga(BigInteger c) {
        BigInteger rendah = BigInteger.ZERO;
        BigInteger tinggi = BigInteger.ONE.shiftLeft(c.bitLength() / 3 + 1);
        while (rendah.compareTo(tinggi) < 0) {
            BigInteger tengah = rendah.add(tinggi).shiftRight(1);
            if (tengah.pow(3).compareTo(c) < 0) {
                rendah = tengah.add(BigInteger.ONE);
            } else {
                tinggi = tengah;
            }
        }
        return rendah;
    }
    // --8<-- [end:akar]

    static BigInteger angka(String teks) {
        return new BigInteger(1, teks.getBytes(StandardCharsets.UTF_8));
    }

    static String teks(BigInteger m) {
        return new String(m.toByteArray(), StandardCharsets.UTF_8);
    }

    // --8<-- [start:utama]
    public static void main(String[] args) {
        BigInteger e = BigInteger.valueOf(65537);

        System.out.println("1. Pollard rho: makin besar prima, makin banyak langkah");
        for (int bit : new int[] {16, 24, 32, 40}) {
            BigInteger p = prima(3, bit - 2);
            BigInteger q = prima(7, bit - 3);
            Hasil h = pollardRho(p.multiply(q));
            System.out.println("   prima " + bit + " bit : " + h.langkah() + " langkah, benar: "
                    + (h.faktor().equals(p) || h.faktor().equals(q)));
        }

        System.out.println("2. Memecahkan pesan dengan memfaktorkan n");
        BigInteger n = prima(3, 30).multiply(prima(7, 29));
        BigInteger c = angka("AMAN?").modPow(e, n); // yang disadap
        BigInteger p = pollardRho(n).faktor();
        BigInteger d = kunciPrivat(p, n.divide(p), e);
        System.out.println("   Pesan  : " + teks(c.modPow(d, n)));

        System.out.println("3. Prima berdekatan, n 2048 bit");
        p = prima(3, 1022);
        BigInteger q = p.add(BigInteger.valueOf(1_000_000)).nextProbablePrime();
        BigInteger[] f = faktorFermat(p.multiply(q), 1_000_000);
        System.out.println("   Fermat : " + (f[0].equals(p) && f[1].equals(q))
                + " dalam " + f[2] + " langkah");

        System.out.println("4. Dua kunci memakai prima yang sama");
        BigInteger bersama = prima(3, 1022);
        BigInteger n1 = bersama.multiply(prima(5, 1021));
        BigInteger n2 = bersama.multiply(prima(7, 1021));
        System.out.println("   FPB(n1, n2) adalah faktornya: " + n1.gcd(n2).equals(bersama));

        System.out.println("5. e = 3 tanpa padding");
        n = prima(3, 1022).multiply(prima(7, 1021));
        c = angka("PIN: 4821").modPow(BigInteger.valueOf(3), n);
        System.out.println("   Pesan  : " + teks(akarPangkatTiga(c)));
    }
    // --8<-- [end:utama]
}
