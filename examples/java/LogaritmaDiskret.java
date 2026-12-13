import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

public class LogaritmaDiskret {
    // Modulus di sini harus di bawah sekitar 3 miliar agar perkalian long tidak meluap.

    // --8<-- [start:pangkat]
    /** basis^pangkat mod m dengan cara kuadratkan-dan-kalikan. */
    static long pangkatMod(long basis, long pangkat, long m) {
        long hasil = 1;
        basis %= m;

        while (pangkat > 0) {
            if ((pangkat & 1) == 1) { // bit terakhir 1
                hasil = hasil * basis % m;
            }
            basis = basis * basis % m;
            pangkat >>= 1;
        }

        return hasil;
    }
    // --8<-- [end:pangkat]

    // --8<-- [start:brute]
    /** Cari c terkecil dengan b^c mod m = a, atau -1. */
    static long logBruteForce(long b, long a, long m) {
        long nilai = 1;
        for (long c = 0; c < m; c++) {
            if (nilai == a) {
                return c;
            }
            nilai = nilai * b % m;
        }
        return -1;
    }
    // --8<-- [end:brute]

    // --8<-- [start:bsgs]
    /** Baby-step giant-step, untuk modulus prima. Sekitar akar m langkah. */
    static long logBabyGiant(long b, long a, long m) {
        long n = (long) Math.sqrt(m) + 1;

        Map<Long, Long> tabel = new HashMap<>(); // baby step: b^j -> j
        long nilai = 1;
        for (long j = 0; j < n; j++) {
            tabel.putIfAbsent(nilai, j);
            nilai = nilai * b % m;
        }

        // b^(-n) mod m
        long loncat = BigInteger.valueOf(b)
                .modPow(BigInteger.valueOf(-n), BigInteger.valueOf(m))
                .longValue();

        long y = a;
        for (long i = 0; i < n; i++) { // giant step
            if (tabel.containsKey(y)) {
                return i * n + tabel.get(y);
            }
            y = y * loncat % m;
        }
        return -1;
    }
    // --8<-- [end:bsgs]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        long b = 6;
        long m = 10_000_019;
        long rahasia = 7_654_321;

        long a = pangkatMod(b, rahasia, m);
        System.out.println(b + "^" + rahasia + " mod " + m + " = " + a);

        long c1 = logBruteForce(b, a, m);
        System.out.println("log_brute_force: c = " + c1 + ", cocok = " + (pangkatMod(b, c1, m) == a));
        long c2 = logBabyGiant(b, a, m);
        System.out.println("log_baby_giant: c = " + c2 + ", cocok = " + (pangkatMod(b, c2, m) == a));
    }
    // --8<-- [end:utama]
}
