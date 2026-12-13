import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.MGF1ParameterSpec;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.spec.SecretKeySpec;

public class RsaHibrida {
    // --8<-- [start:oaep]
    static final OAEPParameterSpec OAEP = new OAEPParameterSpec(
            "SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT);

    static Cipher rsa(int mode, java.security.Key kunci) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPPadding");
        cipher.init(mode, kunci, OAEP);
        return cipher;
    }
    // --8<-- [end:oaep]

    // --8<-- [start:hibrida]
    record Paket(byte[] sesiTerkunci, byte[] nonce, byte[] sandi) { }

    static Paket kirim(byte[] pesan, PublicKey publik) throws GeneralSecurityException {
        KeyGenerator pembangkit = KeyGenerator.getInstance("AES");
        pembangkit.init(256);
        SecretKey sesi = pembangkit.generateKey();

        byte[] nonce = new byte[12];
        new SecureRandom().nextBytes(nonce);
        Cipher aes = Cipher.getInstance("AES/GCM/NoPadding");
        aes.init(Cipher.ENCRYPT_MODE, sesi, new GCMParameterSpec(128, nonce));

        byte[] sesiTerkunci = rsa(Cipher.ENCRYPT_MODE, publik).doFinal(sesi.getEncoded());
        return new Paket(sesiTerkunci, nonce, aes.doFinal(pesan));
    }

    static byte[] terima(Paket paket, PrivateKey privat) throws GeneralSecurityException {
        byte[] sesi = rsa(Cipher.DECRYPT_MODE, privat).doFinal(paket.sesiTerkunci());
        Cipher aes = Cipher.getInstance("AES/GCM/NoPadding");
        aes.init(Cipher.DECRYPT_MODE, new SecretKeySpec(sesi, "AES"),
                new GCMParameterSpec(128, paket.nonce()));
        return aes.doFinal(paket.sandi()); // tag diperiksa di sini
    }
    // --8<-- [end:hibrida]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        KeyPairGenerator pembangkit = KeyPairGenerator.getInstance("RSA");
        pembangkit.initialize(2048);
        KeyPair kunci = pembangkit.generateKeyPair();

        byte[] pesan = "Laporan keuangan bulan ini sudah siap. ".repeat(10)
                .getBytes(StandardCharsets.UTF_8);
        Paket paket = kirim(pesan, kunci.getPublic());

        System.out.println("Panjang pesan          : " + pesan.length + " byte");
        System.out.println("Kunci sesi terenkripsi : " + paket.sesiTerkunci().length + " byte");
        System.out.println("Pesan diterima utuh    : "
                + Arrays.equals(terima(paket, kunci.getPrivate()), pesan));

        paket.sandi()[0] ^= 1;
        try {
            terima(paket, kunci.getPrivate());
        } catch (AEADBadTagException galat) {
            System.out.println("Ciphertext diubah      : Pesan telah diubah");
        }
    }
    // --8<-- [end:utama]
}
