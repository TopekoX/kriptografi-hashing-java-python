import java.math.BigInteger;

public class Ecc {
    /** Titik pada kurva. Titik tak hingga O ditulis null. */
    record Titik(BigInteger x, BigInteger y) {
        static Titik dari(long x, long y) {
            return new Titik(BigInteger.valueOf(x), BigInteger.valueOf(y));
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    // --8<-- [start:kurva]
    /** y^2 = x^3 + ax + b (mod p), g titik generator. */
    record Kurva(BigInteger p, BigInteger a, BigInteger b, Titik g, BigInteger n) {
        boolean ada(Titik t) {
            if (t == null) {
                return true;
            }
            BigInteger kanan = t.x().pow(3).add(a.multiply(t.x())).add(b);
            return t.y().pow(2).subtract(kanan).mod(p).signum() == 0;
        }
    // --8<-- [end:kurva]

    // --8<-- [start:tambah]
        Titik tambah(Titik s, Titik t) {
            if (s == null) {
                return t;
            }
            if (t == null) {
                return s;
            }
            if (s.x().equals(t.x()) && s.y().add(t.y()).mod(p).signum() == 0) {
                return null; // P + (-P) = O
            }

            BigInteger m;
            if (s.equals(t)) { // kemiringan garis singgung
                m = s.x().pow(2).multiply(BigInteger.valueOf(3)).add(a)
                        .multiply(s.y().shiftLeft(1).modInverse(p));
            } else {           // kemiringan garis lewat kedua titik
                m = t.y().subtract(s.y())
                        .multiply(t.x().subtract(s.x()).mod(p).modInverse(p));
            }

            BigInteger x3 = m.pow(2).subtract(s.x()).subtract(t.x()).mod(p);
            BigInteger y3 = m.multiply(s.x().subtract(x3)).subtract(s.y()).mod(p);
            return new Titik(x3, y3);
        }
    // --8<-- [end:tambah]

    // --8<-- [start:kali]
        /** Double-and-add: hitung kP, membaca bit k dari kiri. */
        Titik kali(BigInteger k, Titik titik) {
            Titik hasil = null;
            for (int i = k.bitLength() - 1; i >= 0; i--) {
                hasil = tambah(hasil, hasil);      // gandakan
                if (k.testBit(i)) {
                    hasil = tambah(hasil, titik);  // tambahkan P
                }
            }
            return hasil;
        }
    }
    // --8<-- [end:kali]

    // --8<-- [start:daftar]
    static BigInteger angka(long x) {
        return BigInteger.valueOf(x);
    }

    // Kurva mainan untuk belajar
    static final Kurva KECIL =
            new Kurva(angka(17), angka(2), angka(2), Titik.dari(5, 1), angka(19));
    // --8<-- [end:daftar]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        for (int k = 1; k < 20; k++) {
            Titik titik = KECIL.kali(angka(k), KECIL.g());
            System.out.printf("%2dG = %s%n", k, titik == null ? "O" : titik);
        }
    }
    // --8<-- [end:utama]
}
