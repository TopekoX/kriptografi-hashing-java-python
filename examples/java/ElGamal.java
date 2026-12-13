import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import javax.crypto.interfaces.DHPublicKey;

public class ElGamal {
    static final SecureRandom ACAK = new SecureRandom();

    record Sandi(BigInteger c1, BigInteger c2) { }

    // --8<-- [start:dasar]
    /** Bilangan acak antara 2 dan p-2. */
    static BigInteger acak(BigInteger p) {
        BigInteger x;
        do {
            x = new BigInteger(p.bitLength(), ACAK);
        } while (x.compareTo(BigInteger.TWO) < 0 || x.compareTo(p.subtract(BigInteger.TWO)) > 0);
        return x;
    }

    static Sandi enkripsi(BigInteger m, BigInteger p, BigInteger g, BigInteger h, BigInteger k) {
        return new Sandi(g.modPow(k, p), m.multiply(h.modPow(k, p)).mod(p));
    }

    static BigInteger dekripsi(Sandi s, BigInteger p, BigInteger x) {
        // c1^(p-1-x) sama dengan invers dari c1^x
        BigInteger invers = s.c1().modPow(p.subtract(BigInteger.ONE).subtract(x), p);
        return s.c2().multiply(invers).mod(p);
    }
    // --8<-- [end:dasar]

    // --8<-- [start:k_ulang]
    /** Jika k dipakai dua kali, satu pesan yang diketahui membuka yang lain. */
    static BigInteger tebakDariKSama(BigInteger c2a, BigInteger ma, BigInteger c2b, BigInteger p) {
        return c2b.multiply(ma).multiply(c2a.modInverse(p)).mod(p);
    }
    // --8<-- [end:k_ulang]

    static BigInteger angka(long n) {
        return BigInteger.valueOf(n);
    }

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        BigInteger p = angka(467), g = angka(2), x = angka(127), k = angka(213);
        BigInteger h = g.modPow(x, p);
        Sandi s = enkripsi(angka(100), p, g, h, k);
        System.out.println("Kunci publik h : " + h);
        System.out.println("Ciphertext     : " + s.c1() + " " + s.c2());
        System.out.println("Dekripsi       : " + dekripsi(s, p, x));
        Sandi diubah = new Sandi(s.c1(), s.c2().multiply(BigInteger.TWO).mod(p));
        System.out.println("c2 dikali 2    : " + dekripsi(diubah, p, x));
        Sandi kedua = enkripsi(angka(331), p, g, h, k); // kesalahan: k sama
        System.out.println("Pesan kedua    : "
                + tebakDariKSama(s.c2(), angka(100), kedua.c2(), p));

        // p dan g 2048 bit yang sudah disediakan JDK
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("DH");
        kpg.initialize(2048);
        var parameter = ((DHPublicKey) kpg.generateKeyPair().getPublic()).getParams();
        p = parameter.getP();
        g = parameter.getG();
        x = acak(p);
        h = g.modPow(x, p);

        BigInteger m = new BigInteger(1, "Rapat pukul tujuh".getBytes(StandardCharsets.UTF_8));
        Sandi a = enkripsi(m, p, g, h, acak(p));
        Sandi b = enkripsi(m, p, g, h, acak(p));
        System.out.println("Panjang prima  : " + p.bitLength() + " bit");
        System.out.println("Dekripsi       : "
                + new String(dekripsi(a, p, x).toByteArray(), StandardCharsets.UTF_8));
        System.out.println("Dua ciphertext sama? " + a.equals(b));
    }
    // --8<-- [end:utama]
}
