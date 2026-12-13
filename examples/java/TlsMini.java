import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class TlsMini {
    record Sesi(byte[] klien, byte[] server) { }

    record Paket(byte[] nonce, byte[] sandi) { }

    static byte[] gabung(byte[] a, byte[] b) throws IOException {
        ByteArrayOutputStream hasil = new ByteArrayOutputStream();
        hasil.write(a);
        hasil.write(b);
        return hasil.toByteArray();
    }

    // --8<-- [start:jabat]
    static Sesi jabatTangan(PrivateKey identitasServer, PublicKey publikTepercaya)
            throws GeneralSecurityException, IOException {
        // 1. Klien mengirim kunci ECDH sementara
        KeyPair klien = EcdhStandar.buatKunci();
        // 2. Server membalas, dan MENANDATANGANI kedua kunci
        KeyPair server = EcdhStandar.buatKunci();
        byte[] transkrip = gabung(klien.getPublic().getEncoded(), server.getPublic().getEncoded());
        Signature tanda = Signature.getInstance("SHA256withECDSA");
        tanda.initSign(identitasServer);
        tanda.update(transkrip);
        byte[] cap = tanda.sign();
        // 3. Klien memeriksa tanda tangan dengan kunci publik yang dipercaya
        tanda.initVerify(publikTepercaya);
        tanda.update(transkrip);
        if (!tanda.verify(cap)) {
            throw new SecurityException("Server tidak bisa dipercaya");
        }
        // 4. Keduanya memperoleh rahasia yang sama
        return new Sesi(
                EcdhStandar.rahasiaBersama(klien.getPrivate(), server.getPublic()),
                EcdhStandar.rahasiaBersama(server.getPrivate(), klien.getPublic()));
    }
    // --8<-- [end:jabat]

    // --8<-- [start:data]
    static Cipher aes(int mode, byte[] sesi, byte[] nonce) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(mode, new SecretKeySpec(sesi, "AES"), new GCMParameterSpec(128, nonce));
        return cipher;
    }

    static Paket kunciData(byte[] pesan, byte[] sesi) throws GeneralSecurityException {
        byte[] nonce = new byte[12];
        new SecureRandom().nextBytes(nonce);
        return new Paket(nonce, aes(Cipher.ENCRYPT_MODE, sesi, nonce).doFinal(pesan));
    }

    static byte[] bukaData(Paket paket, byte[] sesi) throws GeneralSecurityException {
        return aes(Cipher.DECRYPT_MODE, sesi, paket.nonce()).doFinal(paket.sandi());
    }
    // --8<-- [end:data]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException, IOException {
        KeyPair identitas = EcdhStandar.buatKunci(); // milik server asli

        Sesi sesi = jabatTangan(identitas.getPrivate(), identitas.getPublic());
        System.out.println("Kunci sesi sama : " + MessageDigest.isEqual(sesi.klien(), sesi.server()));
        Paket paket = kunciData("GET /saldo".getBytes(StandardCharsets.UTF_8), sesi.klien());
        System.out.println("Server membaca  : "
                + new String(bukaData(paket, sesi.server()), StandardCharsets.UTF_8));

        KeyPair palsu = EcdhStandar.buatKunci(); // penyerang tidak punya kunci asli
        try {
            jabatTangan(palsu.getPrivate(), identitas.getPublic());
        } catch (SecurityException galat) {
            System.out.println("Server palsu    : " + galat.getMessage());
        }
    }
    // --8<-- [end:utama]
}
