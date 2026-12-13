import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class DhMitm {
    static final long P = 10_000_019;
    static final long G = 6;

    static long pangkat(long basis, long e) {
        return BigInteger.valueOf(basis)
                .modPow(BigInteger.valueOf(e), BigInteger.valueOf(P))
                .longValue();
    }

    static byte[] sha256(String teks) throws GeneralSecurityException {
        return MessageDigest.getInstance("SHA-256").digest(teks.getBytes(StandardCharsets.UTF_8));
    }

    /** Cipher mainan (XOR, maks. 32 byte). Hanya untuk simulasi. */
    static byte[] sandi(byte[] data, long kunci) throws GeneralSecurityException {
        byte[] aliran = sha256(String.valueOf(kunci));
        byte[] hasil = new byte[data.length];
        for (int i = 0; i < data.length; i++) {
            hasil[i] = (byte) (data[i] ^ aliran[i]);
        }
        return hasil;
    }

    static String teks(byte[] data) {
        return new String(data, StandardCharsets.UTF_8);
    }

    // --8<-- [start:serang]
    static void simulasi() throws GeneralSecurityException {
        long a = 1111, b = 2222; // rahasia Alice dan Bob
        long z = 3333, w = 4444; // rahasia Mallory
        long publikA = pangkat(G, a);
        long publikB = pangkat(G, b);

        // Mallory menahan A dan B, lalu mengirim nilainya sendiri
        long palsuKeBob = pangkat(G, z);
        long palsuKeAlice = pangkat(G, w);

        long kunciAlice = pangkat(palsuKeAlice, a);
        long kunciBob = pangkat(palsuKeBob, b);
        long malloryAlice = pangkat(publikA, w);
        long malloryBob = pangkat(publikB, z);

        System.out.println("Alice & Mallory berbagi kunci: " + (kunciAlice == malloryAlice));
        System.out.println("Bob & Mallory berbagi kunci  : " + (kunciBob == malloryBob));

        byte[] terkirim = sandi("Transfer 100 ke Bob".getBytes(StandardCharsets.UTF_8), kunciAlice);
        byte[] dibaca = sandi(terkirim, malloryAlice);
        byte[] diteruskan = sandi(
                "Transfer 900 ke Mallory".getBytes(StandardCharsets.UTF_8), malloryBob);

        System.out.println("Mallory membaca : " + teks(dibaca));
        System.out.println("Bob menerima    : " + teks(sandi(diteruskan, kunciBob)));
    }
    // --8<-- [end:serang]

    // --8<-- [start:cek]
    static byte[] capHmac(long nilai, String kunciLama) throws GeneralSecurityException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(kunciLama.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
        return mac.doFinal(String.valueOf(nilai).getBytes(StandardCharsets.UTF_8));
    }

    static void ujiPencegahan() throws GeneralSecurityException {
        long palsu = pangkat(G, 3333); // nilai publik milik Mallory

        // Hash saja: Mallory menghitung sendiri hash untuk nilai palsunya
        byte[] cap = sha256(String.valueOf(palsu));
        System.out.println("Hash   -> nilai palsu diterima: "
                + MessageDigest.isEqual(cap, sha256(String.valueOf(palsu))));

        // HMAC: butuh kunci yang hanya dimiliki Alice dan Bob
        cap = capHmac(palsu, "tebakan Mallory");
        System.out.println("HMAC   -> nilai palsu diterima: "
                + MessageDigest.isEqual(cap, capHmac(palsu, "sudah dibagi sebelumnya")));
    }
    // --8<-- [end:cek]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        simulasi();
        System.out.println();
        ujiPencegahan();
    }
    // --8<-- [end:utama]
}
