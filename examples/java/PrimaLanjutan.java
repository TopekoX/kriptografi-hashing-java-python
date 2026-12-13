import java.math.BigInteger;
import java.security.SecureRandom;

public class PrimaLanjutan {
    static final SecureRandom ACAK = new SecureRandom();
    static final BigInteger DUA = BigInteger.TWO;

    /** Bilangan acak pada rentang 2 sampai n - 2. */
    static BigInteger basisAcak(BigInteger n) {
        BigInteger a;
        do {
            a = new BigInteger(n.bitLength(), ACAK);
        } while (a.compareTo(DUA) < 0 || a.compareTo(n.subtract(DUA)) > 0);
        return a;
    }

    // --8<-- [start:fermat]
    static boolean lolosFermat(BigInteger n, BigInteger a) {
        return a.modPow(n.subtract(BigInteger.ONE), n).equals(BigInteger.ONE);
    }
    // --8<-- [end:fermat]

    // --8<-- [start:millerrabin]
    static boolean lolosMillerRabin(BigInteger n, BigInteger a) {
        BigInteger nKurang1 = n.subtract(BigInteger.ONE);
        int s = nKurang1.getLowestSetBit();   // n - 1 = 2^s * d
        BigInteger d = nKurang1.shiftRight(s); // d ganjil

        BigInteger x = a.modPow(d, n);
        if (x.equals(BigInteger.ONE) || x.equals(nKurang1)) {
            return true;
        }

        for (int i = 1; i < s; i++) {
            x = x.multiply(x).mod(n);
            if (x.equals(nKurang1)) {
                return true;
            }
        }

        return false;
    }

    static boolean millerRabin(BigInteger n, int ulang) {
        if (n.compareTo(BigInteger.valueOf(4)) < 0) {
            return n.compareTo(DUA) >= 0;
        }
        if (!n.testBit(0)) {
            return false; // genap
        }

        for (int i = 0; i < ulang; i++) {
            if (!lolosMillerRabin(n, basisAcak(n))) {
                return false;
            }
        }
        return true;
    }
    // --8<-- [end:millerrabin]

    /** 2^k - 1 */
    static BigInteger mersenne(int k) {
        return BigInteger.ONE.shiftLeft(k).subtract(BigInteger.ONE);
    }

    // --8<-- [start:utama]
    public static void main(String[] args) {
        // 561 = 3 x 11 x 17 adalah bilangan Carmichael
        BigInteger n561 = BigInteger.valueOf(561);
        int fermat = 0;
        int rabin = 0;
        for (int a = 2; a < 560; a++) {
            if (lolosFermat(n561, BigInteger.valueOf(a))) {
                fermat++;
            }
            if (lolosMillerRabin(n561, BigInteger.valueOf(a))) {
                rabin++;
            }
        }
        System.out.println("Basis yang tertipu pada 561, dari 558");
        System.out.println("  Fermat      : " + fermat);
        System.out.println("  Miller-Rabin: " + rabin);

        for (BigInteger n : new BigInteger[] {
                mersenne(89), mersenne(107), mersenne(61).multiply(mersenne(89))}) {
            System.out.println(n + " -> " + (millerRabin(n, 40) ? "mungkin prima" : "komposit"));
        }
    }
    // --8<-- [end:utama]
}
