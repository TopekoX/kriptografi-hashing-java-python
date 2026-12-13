import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.Arrays;

public class TandaTangan {
    // --8<-- [start:pss]
    static Signature pss() throws GeneralSecurityException {
        Signature s = Signature.getInstance("RSASSA-PSS");
        s.setParameter(new PSSParameterSpec(
                "SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
        return s;
    }

    static byte[] tandaTangani(byte[] pesan, PrivateKey privat) throws GeneralSecurityException {
        Signature s = pss();
        s.initSign(privat);
        s.update(pesan);
        return s.sign();
    }

    static boolean verifikasi(byte[] pesan, byte[] ttd, PublicKey publik)
            throws GeneralSecurityException {
        Signature s = pss();
        s.initVerify(publik);
        s.update(pesan);
        return s.verify(ttd);
    }
    // --8<-- [end:pss]

    // --8<-- [start:ed25519]
    static void demoEd25519(byte[] pesan) throws GeneralSecurityException {
        KeyPair kunci = KeyPairGenerator.getInstance("Ed25519").generateKeyPair();
        Signature s = Signature.getInstance("Ed25519");
        s.initSign(kunci.getPrivate());
        s.update(pesan);
        byte[] ttd = s.sign();
        s.initVerify(kunci.getPublic());
        s.update(pesan);
        System.out.println("Ed25519                  : " + ttd.length + " byte, " + s.verify(ttd));
    }
    // --8<-- [end:ed25519]

    // --8<-- [start:polos]
    static boolean periksaPolos(BigInteger m, BigInteger s, BigInteger e, BigInteger n) {
        return s.modPow(e, n).equals(m);
    }

    static void demoPemalsuan() {
        BigInteger e = BigInteger.valueOf(17);
        BigInteger d = BigInteger.valueOf(157);
        BigInteger n = BigInteger.valueOf(2773);
        BigInteger s5 = BigInteger.valueOf(5).modPow(d, n);
        BigInteger s7 = BigInteger.valueOf(7).modPow(d, n);
        BigInteger palsu = s5.multiply(s7).mod(n); // tanpa kunci privat
        System.out.println("Tanda tangan 5 dan 7     : " + s5 + " " + s7);
        System.out.println("Palsu untuk 35 diterima  : "
                + periksaPolos(BigInteger.valueOf(35), palsu, e, n));
        BigInteger s = BigInteger.valueOf(1234); // pilih tanda tangan dulu
        BigInteger m = s.modPow(e, n);
        System.out.println("Pasangan karangan        : " + m + " " + s + " "
                + periksaPolos(m, s, e, n));
    }
    // --8<-- [end:polos]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        demoPemalsuan();

        KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
        kpg.initialize(2048);
        KeyPair kunci = kpg.generateKeyPair();
        KeyPair lain = kpg.generateKeyPair();

        String teks = "KIRIM UANG 100 RIBU KE REKENING BUDI";
        byte[] pesan = teks.getBytes(StandardCharsets.UTF_8);
        byte[] palsu = teks.replace("100", "999").getBytes(StandardCharsets.UTF_8);
        byte[] ttd = tandaTangani(pesan, kunci.getPrivate());

        System.out.println("Panjang tanda tangan     : " + ttd.length + " byte");
        System.out.println("Pesan asli               : " + verifikasi(pesan, ttd, kunci.getPublic()));
        System.out.println("Pesan diubah             : " + verifikasi(palsu, ttd, kunci.getPublic()));
        System.out.println("Kunci publik lain        : " + verifikasi(pesan, ttd, lain.getPublic()));
        System.out.println("Tanda tangan dua kali sama: "
                + Arrays.equals(tandaTangani(pesan, kunci.getPrivate()), ttd));
        demoEd25519(pesan);
    }
    // --8<-- [end:utama]
}
