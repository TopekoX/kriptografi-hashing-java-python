import java.util.Arrays;

public class RsaAritmetika {
    // --8<-- [start:fpb]
    /** Algoritma Euclidean, versi rekursif. */
    static long fpb(long a, long b) {
        return b == 0 ? a : fpb(b, a % b);
    }

    static long fpbIteratif(long a, long b) {
        while (b != 0) {
            long sisa = a % b;
            a = b;
            b = sisa;
        }
        return a;
    }
    // --8<-- [end:fpb]

    // --8<-- [start:brute]
    /** Coba semua kandidat. Hanya layak untuk m kecil. */
    static long inversBrute(long a, long m) {
        for (long x = 1; x < m; x++) {
            if (a * x % m == 1) {
                return x;
            }
        }
        return -1;
    }
    // --8<-- [end:brute]

    // --8<-- [start:diperluas]
    /** Kembalikan {g, x, y} sehingga a*x + b*y = g = FPB(a, b). */
    static long[] fpbDiperluas(long a, long b) {
        if (b == 0) {
            return new long[] {a, 1, 0};
        }

        long[] h = fpbDiperluas(b, a % b);
        return new long[] {h[0], h[2], h[1] - (a / b) * h[2]};
    }

    static long inversModular(long a, long m) {
        long[] h = fpbDiperluas(a % m, m);
        return h[0] == 1 ? Math.floorMod(h[1], m) : -1;
    }
    // --8<-- [end:diperluas]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        System.out.println("FPB(1071, 462) = " + fpb(1071, 462) + " " + fpbIteratif(1071, 462));
        System.out.println("Invers 17 mod 2668 (brute)     : " + inversBrute(17, 2668));
        System.out.println("Invers 17 mod 2668 (diperluas) : " + inversModular(17, 2668));
        System.out.println("Invers 6 mod 15                : " + inversModular(6, 15));
        System.out.println("fpbDiperluas(17, 2668)         : "
                + Arrays.toString(fpbDiperluas(17, 2668)));
    }
    // --8<-- [end:utama]
}
