import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.ECGenParameterSpec;
import javax.crypto.KeyAgreement;

public class EcdhStandar {
    // --8<-- [start:ecdh]
    static KeyPair buatKunci() throws GeneralSecurityException {
        KeyPairGenerator pembangkit = KeyPairGenerator.getInstance("EC");
        pembangkit.initialize(new ECGenParameterSpec("secp256r1")); // P-256
        return pembangkit.generateKeyPair();
    }

    static byte[] rahasiaBersama(PrivateKey privat, PublicKey publikLawan)
            throws GeneralSecurityException {
        KeyAgreement ecdh = KeyAgreement.getInstance("ECDH");
        ecdh.init(privat);
        ecdh.doPhase(publikLawan, true);
        return MessageDigest.getInstance("SHA-256").digest(ecdh.generateSecret());
    }
    // --8<-- [end:ecdh]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        KeyPair alice = buatKunci();
        KeyPair bob = buatKunci();

        byte[] kunciA = rahasiaBersama(alice.getPrivate(), bob.getPublic());
        byte[] kunciB = rahasiaBersama(bob.getPrivate(), alice.getPublic());

        System.out.println("P-256: kunci sama  : " + MessageDigest.isEqual(kunciA, kunciB));
        System.out.println("P-256: panjang     : " + kunciA.length + " byte");
    }
    // --8<-- [end:utama]
}
