import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HexFormat;

public class PascaKuantum {
    static final int Q = 3329, N = 16, M = 64;
    static final SecureRandom ACAK = new SecureRandom();

    static byte[] sha(byte[]... bagian) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        for (byte[] b : bagian) {
            md.update(b);
        }
        return md.digest();
    }

    static byte[] byteDari(String teks) {
        return teks.getBytes(StandardCharsets.UTF_8);
    }

    // --8<-- [start:shor]
    /** Bagian yang dipercepat komputer kuantum; di sini dicoba satu per satu. */
    static int periode(long a, long n) {
        int r = 1;
        for (long x = a % n; x != 1; x = x * a % n) {
            r++;
        }
        return r;
    }

    static String faktorDariPeriode(long a, long n) {
        int r = periode(a, n);
        if (r % 2 == 0) {
            BigInteger bn = BigInteger.valueOf(n);
            BigInteger x = BigInteger.valueOf(a).modPow(BigInteger.valueOf(r / 2), bn);
            long p = x.subtract(BigInteger.ONE).gcd(bn).longValue();
            if (p > 1 && p < n) {
                return "r = " + r + ", faktor " + Math.min(p, n / p) + " dan " + Math.max(p, n / p);
            }
        }
        return "r = " + r + ", coba a lain";
    }
    // --8<-- [end:shor]

    // --8<-- [start:lamport]
    static int[] bitPesan(String pesan) throws NoSuchAlgorithmException {
        byte[] h = sha(byteDari(pesan));
        int[] bit = new int[256];
        for (int i = 0; i < 256; i++) {
            bit[i] = (h[i / 8] >> (7 - i % 8)) & 1;
        }
        return bit;
    }

    static byte[][][] kunciPrivat(String benih) throws NoSuchAlgorithmException {
        byte[][][] privat = new byte[256][2][];
        for (int i = 0; i < 256; i++) {
            for (int b = 0; b < 2; b++) {
                privat[i][b] = sha(byteDari(benih),
                        new byte[] {(byte) (i >> 8), (byte) i}, new byte[] {(byte) b});
            }
        }
        return privat;
    }

    static byte[][][] kunciPublik(byte[][][] privat) throws NoSuchAlgorithmException {
        byte[][][] publik = new byte[256][2][];
        for (int i = 0; i < 256; i++) {
            publik[i][0] = sha(privat[i][0]);
            publik[i][1] = sha(privat[i][1]);
        }
        return publik;
    }

    static byte[][] tanda(String pesan, byte[][][] privat) throws NoSuchAlgorithmException {
        int[] bit = bitPesan(pesan);
        byte[][] ttd = new byte[256][];
        for (int i = 0; i < 256; i++) {
            ttd[i] = privat[i][bit[i]];
        }
        return ttd;
    }

    static boolean periksa(String pesan, byte[][] ttd, byte[][][] publik)
            throws NoSuchAlgorithmException {
        int[] bit = bitPesan(pesan);
        for (int i = 0; i < 256; i++) {
            if (!Arrays.equals(sha(ttd[i]), publik[i][bit[i]])) {
                return false;
            }
        }
        return true;
    }
    // --8<-- [end:lamport]

    // --8<-- [start:lwe]
    record KunciPublik(int[][] a, int[] b) { }

    record Sandi(int[] u, int v) { }

    static int[] rahasia() {
        return ACAK.ints(N, 0, Q).toArray();
    }

    static KunciPublik kunciLwe(int[] s) {
        int[][] a = new int[M][];
        int[] b = new int[M];
        for (int i = 0; i < M; i++) {
            a[i] = ACAK.ints(N, 0, Q).toArray();
            int jumlah = ACAK.nextInt(3) - 1; // galat kecil: -1, 0, atau 1
            for (int j = 0; j < N; j++) {
                jumlah = (jumlah + a[i][j] * s[j]) % Q;
            }
            b[i] = Math.floorMod(jumlah, Q);
        }
        return new KunciPublik(a, b);
    }

    static Sandi enkripsiBit(int bit, KunciPublik publik) {
        int[] u = new int[N];
        int v = bit * (Q / 2);
        for (int i = 0; i < M; i++) {
            if (ACAK.nextBoolean()) {
                for (int j = 0; j < N; j++) {
                    u[j] = (u[j] + publik.a()[i][j]) % Q;
                }
                v = (v + publik.b()[i]) % Q;
            }
        }
        return new Sandi(u, v);
    }

    static int dekripsiBit(Sandi c, int[] s) {
        int d = c.v();
        for (int j = 0; j < N; j++) {
            d = Math.floorMod(d - c.u()[j] * s[j], Q);
        }
        return d > Q / 4 && d < 3 * Q / 4 ? 1 : 0; // dekat q/2 atau dekat 0?
    }
    // --8<-- [end:lwe]

    // --8<-- [start:utama]
    public static void main(String[] args) throws NoSuchAlgorithmException {
        System.out.println("Periode 7 mod 15   : " + faktorDariPeriode(7, 15));
        System.out.println("Periode 3 mod 3233 : " + faktorDariPeriode(3, 3233));

        byte[][][] privat = kunciPrivat("benih contoh"); // benih asli harus acak
        byte[][][] publik = kunciPublik(privat);
        byte[][] ttd = tanda("bayar 100", privat);
        System.out.println("Tanda tangan       : " + Arrays.stream(ttd).mapToInt(x -> x.length).sum()
                + " byte");
        System.out.println("Awal tanda tangan  : " + HexFormat.of().formatHex(ttd[0], 0, 16));
        System.out.println("Pesan asli         : " + periksa("bayar 100", ttd, publik));
        System.out.println("Pesan diubah       : " + periksa("bayar 999", ttd, publik));
        int[] x = bitPesan("bayar 100"), y = bitPesan("bayar 999");
        int beda = 0;
        for (int i = 0; i < 256; i++) {
            beda += x[i] ^ y[i];
        }
        System.out.println("Bocor jika kunci dipakai 2x: " + beda + " dari 256 posisi");

        int[] s = rahasia();
        KunciPublik pub = kunciLwe(s);
        byte[] pesan = byteDari("HALO");
        byte[] buka = new byte[pesan.length];
        int jumlah = 0;
        for (int i = 0; i < pesan.length; i++) {
            for (int k = 7; k >= 0; k--) {
                Sandi c = enkripsiBit((pesan[i] >> k) & 1, pub);
                buka[i] |= (byte) (dekripsiBit(c, s) << k);
                jumlah++;
            }
        }
        System.out.println("Bit terenkripsi    : " + jumlah);
        System.out.println("Dekripsi LWE       : " + new String(buka, StandardCharsets.UTF_8));
    }
    // --8<-- [end:utama]
}
