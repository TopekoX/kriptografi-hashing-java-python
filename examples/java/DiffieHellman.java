import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

public class DiffieHellman {
    // --8<-- [start:inti]
    private static final SecureRandom ACAK = new SecureRandom();

    static BigInteger kunciRahasia(BigInteger p) {
        BigInteger batas = p.subtract(BigInteger.valueOf(3)); // hasil: 2 .. p-2
        BigInteger x;
        do {
            x = new BigInteger(batas.bitLength(), ACAK);
        } while (x.compareTo(batas) >= 0);
        return x.add(BigInteger.TWO);
    }

    static BigInteger kunciPublik(BigInteger g, BigInteger rahasia, BigInteger p) {
        return g.modPow(rahasia, p);
    }

    static BigInteger rahasiaBersama(BigInteger publikLawan, BigInteger rahasia, BigInteger p) {
        return publikLawan.modPow(rahasia, p);
    }
    // --8<-- [end:inti]

    // --8<-- [start:primitif]
    /** g akar primitif dari prima p jika g^((p-1)/q) != 1 untuk tiap faktor prima q. */
    static boolean akarPrimitif(long g, long p) {
        long sisa = p - 1;
        for (long q = 2; sisa > 1; q++) {
            if (sisa % q == 0) {
                BigInteger hasil = BigInteger.valueOf(g)
                        .modPow(BigInteger.valueOf((p - 1) / q), BigInteger.valueOf(p));
                if (hasil.equals(BigInteger.ONE)) {
                    return false;
                }
                while (sisa % q == 0) {
                    sisa /= q;
                }
            }
        }
        return true;
    }
    // --8<-- [end:primitif]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        BigInteger p = BigInteger.valueOf(23); // diketahui semua orang
        BigInteger g = BigInteger.valueOf(5);

        BigInteger a = BigInteger.valueOf(6);  // rahasia Alice (tetap agar mudah dicek)
        BigInteger b = BigInteger.valueOf(15); // rahasia Bob
        BigInteger publikA = kunciPublik(g, a, p);
        BigInteger publikB = kunciPublik(g, b, p);

        System.out.println("Alice mengirim A = " + publikA);
        System.out.println("Bob mengirim B   = " + publikB);
        System.out.println("Alice menghitung : " + rahasiaBersama(publikB, a, p));
        System.out.println("Bob menghitung   : " + rahasiaBersama(publikA, b, p));

        List<Integer> akar = new ArrayList<>();
        for (int x = 2; x < 23; x++) {
            if (akarPrimitif(x, 23)) {
                akar.add(x);
            }
        }
        System.out.println("Akar primitif 23 : " + akar);
    }
    // --8<-- [end:utama]
}
