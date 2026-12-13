import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class SshMini {

    // --8<-- [start:kunci]
    static KeyPair buatKunci() throws GeneralSecurityException {
        return KeyPairGenerator.getInstance("Ed25519").generateKeyPair();
    }

    static String sidikJari(PublicKey publik) throws GeneralSecurityException {
        byte[] ringkas = MessageDigest.getInstance("SHA-256").digest(publik.getEncoded());
        return "SHA256:" + Base64.getEncoder().withoutPadding().encodeToString(ringkas);
    }
    // --8<-- [end:kunci]

    // --8<-- [start:tanda]
    static byte[] tandaTangani(byte[] data, PrivateKey privat) throws GeneralSecurityException {
        Signature s = Signature.getInstance("Ed25519");
        s.initSign(privat);
        s.update(data);
        return s.sign();
    }

    static boolean cocok(byte[] data, byte[] cap, PublicKey publik)
            throws GeneralSecurityException {
        Signature s = Signature.getInstance("Ed25519");
        s.initVerify(publik);
        s.update(data);
        return s.verify(cap);
    }
    // --8<-- [end:tanda]

    // --8<-- [start:klien]
    /** Seperti berkas known_hosts: percaya pada pertemuan pertama. */
    static String periksaServer(Map<String, String> catatan, String nama, PublicKey publik)
            throws GeneralSecurityException {
        String jari = sidikJari(publik);
        String lama = catatan.putIfAbsent(nama, jari);
        if (lama == null) {
            return "baru, dicatat";
        }
        return lama.equals(jari) ? "dikenal" : "BERUBAH, batalkan";
    }
    // --8<-- [end:klien]

    // --8<-- [start:masuk]
    /** Klien menandatangani nomor sesi; kunci privat tidak pernah dikirim. */
    static boolean masuk(Set<PublicKey> terdaftar, PublicKey publik, PrivateKey privat,
            byte[] sesi) throws GeneralSecurityException {
        if (!terdaftar.contains(publik)) { // seperti berkas authorized_keys
            return false;
        }
        return cocok(sesi, tandaTangani(sesi, privat), publik);
    }
    // --8<-- [end:masuk]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        KeyPair ani = buatKunci(), server = buatKunci(), palsu = buatKunci(), lain = buatKunci();

        Map<String, String> catatan = new HashMap<>();
        System.out.println("Sambungan 1     : "
                + periksaServer(catatan, "server.contoh", server.getPublic()));
        System.out.println("Sambungan 2     : "
                + periksaServer(catatan, "server.contoh", server.getPublic()));
        System.out.println("Server ditukar  : "
                + periksaServer(catatan, "server.contoh", palsu.getPublic()));

        Set<PublicKey> terdaftar = Set.of(ani.getPublic());
        byte[] sesi = new byte[32];
        new SecureRandom().nextBytes(sesi);
        System.out.println("Ani masuk       : "
                + masuk(terdaftar, ani.getPublic(), ani.getPrivate(), sesi));
        System.out.println("Kunci asing     : "
                + masuk(terdaftar, lain.getPublic(), lain.getPrivate(), sesi));
        System.out.println("Tanpa privat Ani: "
                + masuk(terdaftar, ani.getPublic(), lain.getPrivate(), sesi));

        byte[] capLama = tandaTangani(sesi, ani.getPrivate());
        byte[] sesiBaru = new byte[32];
        new SecureRandom().nextBytes(sesiBaru);
        System.out.println("Cap lama dipakai: " + cocok(sesiBaru, capLama, ani.getPublic()));
    }
    // --8<-- [end:utama]
}
