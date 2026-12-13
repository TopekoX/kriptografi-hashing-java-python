import java.math.BigInteger;

// RSA "mini" dengan bilangan kecil, hanya untuk belajar. TIDAK AMAN.
public class RsaMini {
    public static void main(String[] args) {
        BigInteger p = BigInteger.valueOf(61);
        BigInteger q = BigInteger.valueOf(53);
        BigInteger n = p.multiply(q);                                   // 3233
        BigInteger phi = p.subtract(BigInteger.ONE)
                          .multiply(q.subtract(BigInteger.ONE));        // 3120
        BigInteger e = BigInteger.valueOf(17);                          // eksponen publik
        BigInteger d = e.modInverse(phi);                               // eksponen private

        BigInteger m = BigInteger.valueOf(65);  // pesan berupa angka, < n
        BigInteger c = m.modPow(e, n);          // enkripsi dengan public key
        BigInteger asli = c.modPow(d, n);       // dekripsi dengan private key

        System.out.println("Public key : (e=" + e + ", n=" + n + ")");
        System.out.println("Private key: (d=" + d + ", n=" + n + ")");
        System.out.println("Plaintext  : " + m);
        System.out.println("Ciphertext : " + c);
        System.out.println("Dekripsi   : " + asli);
    }
}
