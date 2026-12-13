import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class UjungKeUjung {

    // prima kecil untuk peragaan; aplikasi nyata memakai X25519
    static final BigInteger P = BigInteger.ONE.shiftLeft(127).subtract(BigInteger.ONE);
    static final BigInteger G = BigInteger.valueOf(3);

    static byte[] hmac(byte[] kunci, byte[] data) throws GeneralSecurityException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(kunci, "HmacSHA256"));
        return mac.doFinal(data);
    }

    static byte[] h(byte[] kunci, String label) throws GeneralSecurityException {
        return hmac(kunci, label.getBytes(StandardCharsets.UTF_8));
    }

    static byte[] sha256(byte[] data) throws GeneralSecurityException {
        return MessageDigest.getInstance("SHA-256").digest(data);
    }

    /** Bilangan menjadi tepat 16 byte. */
    static byte[] enamBelas(BigInteger x) {
        byte[] mentah = x.toByteArray();
        byte[] hasil = new byte[16];
        int n = Math.min(mentah.length, 16);
        System.arraycopy(mentah, mentah.length - n, hasil, 16 - n, n);
        return hasil;
    }

    // --8<-- [start:sepakat]
    static BigInteger publik(BigInteger privat) {
        return G.modPow(privat, P);
    }

    static byte[] rahasia(BigInteger privat, BigInteger publikLawan)
            throws GeneralSecurityException {
        return sha256(enamBelas(publikLawan.modPow(privat, P)));
    }
    // --8<-- [end:sepakat]

    // --8<-- [start:putar]
    /** Satu langkah roda gigi: {kunci pesan, keadaan rantai berikutnya}. */
    static byte[][] putar(byte[] rantai) throws GeneralSecurityException {
        return new byte[][] {h(rantai, "pesan"), h(rantai, "rantai")};
    }
    // --8<-- [end:putar]

    // --8<-- [start:kunci]
    static byte[] campur(byte[] kunci, byte[] data) throws GeneralSecurityException {
        byte[] hasil = new byte[data.length];
        byte[] aliran = new byte[0];
        for (int i = 0; i < data.length; i++) {
            if (i % 32 == 0) {
                aliran = h(kunci, "aliran" + i / 32);
            }
            hasil[i] = (byte) (data[i] ^ aliran[i % 32]);
        }
        return hasil;
    }

    /** Cipher mainan: XOR aliran + MAC. Pakai AES-GCM di aplikasi nyata. */
    static byte[] kunciPesan(byte[] kunci, String teks) throws GeneralSecurityException {
        byte[] sandi = campur(kunci, teks.getBytes(StandardCharsets.UTF_8));
        byte[] paket = Arrays.copyOf(sandi, sandi.length + 32);
        System.arraycopy(hmac(kunci, sandi), 0, paket, sandi.length, 32);
        return paket;
    }

    static String bukaPesan(byte[] kunci, byte[] paket) throws GeneralSecurityException {
        byte[] sandi = Arrays.copyOf(paket, paket.length - 32);
        byte[] cap = Arrays.copyOfRange(paket, paket.length - 32, paket.length);
        if (!MessageDigest.isEqual(cap, hmac(kunci, sandi))) {
            return null;
        }
        return new String(campur(kunci, sandi), StandardCharsets.UTF_8);
    }
    // --8<-- [end:kunci]

    // --8<-- [start:aman]
    /** Angka yang dicocokkan kedua orang lewat jalur lain. */
    static String nomorAman(BigInteger a, BigInteger b) throws GeneralSecurityException {
        byte[] data = new byte[32];
        System.arraycopy(enamBelas(a.min(b)), 0, data, 0, 16);
        System.arraycopy(enamBelas(a.max(b)), 0, data, 16, 16);
        BigInteger angka = new BigInteger(1, Arrays.copyOf(sha256(data), 8))
                .mod(BigInteger.TEN.pow(10));
        String s = String.format("%010d", angka);
        return s.substring(0, 5) + " " + s.substring(5);
    }
    // --8<-- [end:aman]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        BigInteger a = new BigInteger("123456789012345"); // tetap agar bisa dicocokkan
        BigInteger b = new BigInteger("987654321098765");
        BigInteger publikA = publik(a), publikB = publik(b);
        byte[] ani = rahasia(a, publikB);
        byte[] budi = rahasia(b, publikA);
        System.out.println("Rahasia sama   : " + Arrays.equals(ani, budi));
        System.out.println("Nomor aman     : " + nomorAman(publikA, publikB));

        List<String> kunci = new ArrayList<>();
        byte[] paket = null, kBudi = null;
        for (String teks : new String[] {"Halo Budi", "Halo Budi", "Besok jadi?"}) {
            byte[][] sisiAni = putar(ani), sisiBudi = putar(budi);
            ani = sisiAni[1];
            budi = sisiBudi[1];
            kBudi = sisiBudi[0];
            paket = kunciPesan(sisiAni[0], teks);
            kunci.add(HexFormat.of().formatHex(sisiAni[0]));
            String terlihat = HexFormat.of().formatHex(paket, 0, paket.length - 32);
            System.out.println("Server melihat " + terlihat.substring(0, 16)
                    + "  Budi membaca: " + bukaPesan(kBudi, paket));
        }

        System.out.println("Kunci berbeda  : " + (new HashSet<>(kunci).size() == 3));
        byte[] rusak = paket.clone();
        rusak[0] ^= 1;
        System.out.println("Paket diubah   : " + bukaPesan(kBudi, rusak));

        BigInteger c = new BigInteger("555555555555"); // server yang menyelipkan kuncinya
        System.out.println("Nomor disusupi : " + nomorAman(publikA, publik(c)));
    }
    // --8<-- [end:utama]
}
