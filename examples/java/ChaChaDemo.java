import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.HexFormat;
import javax.crypto.Cipher;
import javax.crypto.spec.ChaCha20ParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class ChaChaDemo {
    // --8<-- [start:chacha]
    static byte[] chacha20(int mode, byte[] data, byte[] kunci, byte[] nonce)
            throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("ChaCha20");
        cipher.init(mode, new SecretKeySpec(kunci, "ChaCha20"),
                new ChaCha20ParameterSpec(nonce, 1)); // penghitung mulai dari 1
        return cipher.doFinal(data);
    }
    // --8<-- [end:chacha]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        byte[] kunci = new byte[32]; // contoh; kunci asli harus acak
        for (int i = 0; i < 32; i++) {
            kunci[i] = (byte) i;
        }
        byte[] nonce = HexFormat.of().parseHex("000000000000004a00000000");
        byte[] pesan = "Ladies and Gentlemen of the class of '99: cipher aliran."
                .getBytes(StandardCharsets.UTF_8);

        byte[] sandi = chacha20(Cipher.ENCRYPT_MODE, pesan, kunci, nonce);
        System.out.println("Ciphertext: " + HexFormat.of().formatHex(sandi, 0, 24));
        System.out.println("Panjang   : " + pesan.length + " -> " + sandi.length);
        System.out.println("Dekripsi  : " + new String(
                chacha20(Cipher.DECRYPT_MODE, sandi, kunci, nonce), StandardCharsets.UTF_8));
    }
    // --8<-- [end:utama]
}
