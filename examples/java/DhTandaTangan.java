import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;

public class DhTandaTangan {
    // --8<-- [start:tanda]
    static byte[] tandaTangani(byte[] data, PrivateKey kunci) throws GeneralSecurityException {
        Signature tanda = Signature.getInstance("SHA256withRSA");
        tanda.initSign(kunci);
        tanda.update(data);
        return tanda.sign();
    }

    static boolean periksa(byte[] data, byte[] cap, PublicKey kunci)
            throws GeneralSecurityException {
        Signature tanda = Signature.getInstance("SHA256withRSA");
        tanda.initVerify(kunci);
        tanda.update(data);
        return tanda.verify(cap);
    }
    // --8<-- [end:tanda]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        // Kunci identitas jangka panjang (RSA), terpisah dari kunci Diffie-Hellman
        KeyPairGenerator identitas = KeyPairGenerator.getInstance("RSA");
        identitas.initialize(2048);
        KeyPair alice = identitas.generateKeyPair();
        KeyPair mallory = identitas.generateKeyPair();

        KeyPairGenerator dh = KeyPairGenerator.getInstance("DH");
        dh.initialize(2048);
        byte[] publikDhAlice = dh.generateKeyPair().getPublic().getEncoded();
        byte[] publikDhMallory = dh.generateKeyPair().getPublic().getEncoded();

        byte[] capAlice = tandaTangani(publikDhAlice, alice.getPrivate());
        byte[] capMallory = tandaTangani(publikDhMallory, mallory.getPrivate());

        // Bob memeriksa dengan kunci publik Alice yang sudah ia percayai
        System.out.println("Dari Alice           : "
                + periksa(publikDhAlice, capAlice, alice.getPublic()));
        System.out.println("Diganti Mallory      : "
                + periksa(publikDhMallory, capAlice, alice.getPublic()));
        System.out.println("Ditandatangani sendiri: "
                + periksa(publikDhMallory, capMallory, alice.getPublic()));
    }
    // --8<-- [end:utama]
}
