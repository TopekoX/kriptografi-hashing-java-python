import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.util.Arrays;

public class EcdsaStandar {
    // --8<-- [start:tanda]
    static byte[] tandaTangani(String pesan, PrivateKey privat)
            throws GeneralSecurityException {
        Signature ecdsa = Signature.getInstance("SHA256withECDSA");
        ecdsa.initSign(privat);
        ecdsa.update(pesan.getBytes(StandardCharsets.UTF_8));
        return ecdsa.sign();
    }

    static boolean periksa(String pesan, byte[] tanda, PublicKey publik)
            throws GeneralSecurityException {
        Signature ecdsa = Signature.getInstance("SHA256withECDSA");
        ecdsa.initVerify(publik);
        ecdsa.update(pesan.getBytes(StandardCharsets.UTF_8));
        return ecdsa.verify(tanda);
    }
    // --8<-- [end:tanda]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        KeyPair kunci = EcdhStandar.buatKunci();
        String pesan = "Alice membayar Bob 50 ribu";
        byte[] tanda = tandaTangani(pesan, kunci.getPrivate());

        System.out.println("Pesan asli          : " + periksa(pesan, tanda, kunci.getPublic()));
        System.out.println("Pesan diubah        : "
                + periksa("Alice membayar Bob 500 ribu", tanda, kunci.getPublic()));
        System.out.println("Kunci publik lain   : "
                + periksa(pesan, tanda, EcdhStandar.buatKunci().getPublic()));
        System.out.println("Tanda tangan ulang sama: "
                + Arrays.equals(tandaTangani(pesan, kunci.getPrivate()), tanda));
    }
    // --8<-- [end:utama]
}
