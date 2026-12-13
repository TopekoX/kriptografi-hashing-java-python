import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.HexFormat;
import javax.crypto.KeyAgreement;

public class DhStandar {
    // --8<-- [start:sepakat]
    /** Rahasia bersama, lalu di-hash menjadi kunci 256 bit. */
    static byte[] sepakati(PrivateKey milikSaya, PublicKey milikLawan)
            throws GeneralSecurityException {
        KeyAgreement ka = KeyAgreement.getInstance("DH");
        ka.init(milikSaya);
        ka.doPhase(milikLawan, true);
        return MessageDigest.getInstance("SHA-256").digest(ka.generateSecret());
    }
    // --8<-- [end:sepakat]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        KeyPairGenerator pembangkit = KeyPairGenerator.getInstance("DH");
        pembangkit.initialize(2048);

        KeyPair alice = pembangkit.generateKeyPair();
        KeyPair bob = pembangkit.generateKeyPair();

        byte[] kunciAlice = sepakati(alice.getPrivate(), bob.getPublic());
        byte[] kunciBob = sepakati(bob.getPrivate(), alice.getPublic());

        System.out.println("Kunci Alice : " + HexFormat.of().formatHex(kunciAlice));
        System.out.println("Kunci Bob   : " + HexFormat.of().formatHex(kunciBob));
        System.out.println("Sama        : " + MessageDigest.isEqual(kunciAlice, kunciBob));
    }
    // --8<-- [end:utama]
}
