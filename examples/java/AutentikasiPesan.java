import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.HexFormat;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class AutentikasiPesan {
    // --8<-- [start:periksa]
    static byte[] buatTag(byte[] kunci, byte[] pesan) throws GeneralSecurityException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(kunci, "HmacSHA256"));
        return mac.doFinal(pesan);
    }

    static boolean periksa(byte[] kunci, byte[] pesan, byte[] tag)
            throws GeneralSecurityException {
        // isEqual: waktunya tidak membocorkan posisi yang salah
        return MessageDigest.isEqual(buatTag(kunci, pesan), tag);
    }
    // --8<-- [end:periksa]

    // --8<-- [start:manual]
    /** HMAC-SHA256 ditulis sesuai definisinya. */
    static byte[] hmacManual(byte[] kunci, byte[] pesan) throws GeneralSecurityException {
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        if (kunci.length > 64) {
            kunci = sha.digest(kunci);
        }
        byte[] ipad = new byte[64];
        byte[] opad = new byte[64];
        for (int i = 0; i < 64; i++) {
            byte k = i < kunci.length ? kunci[i] : 0;
            ipad[i] = (byte) (k ^ 0x36);
            opad[i] = (byte) (k ^ 0x5c);
        }
        sha.update(ipad);
        byte[] dalam = sha.digest(pesan);
        sha.update(opad);
        return sha.digest(dalam);
    }
    // --8<-- [end:manual]

    static byte[] byteDari(String teks) {
        return teks.getBytes(StandardCharsets.UTF_8);
    }

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        byte[] kunci = byteDari("kunci-mac-rahasia"); // contoh; kunci asli harus acak
        String pesan = "KIRIM UANG 100 RIBU KE REKENING BUDI";

        byte[] tag = buatTag(kunci, byteDari(pesan));
        System.out.println("Tag          : " + HexFormat.of().formatHex(tag));
        System.out.println("Cara manual  : "
                + MessageDigest.isEqual(hmacManual(kunci, byteDari(pesan)), tag));
        System.out.println("Pesan asli   : " + periksa(kunci, byteDari(pesan), tag));
        System.out.println("Pesan diubah : "
                + periksa(kunci, byteDari(pesan.replace("100", "999")), tag));
        System.out.println("Kunci salah  : " + periksa(byteDari("tebakan"), byteDari(pesan), tag));
    }
    // --8<-- [end:utama]
}
