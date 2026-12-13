import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.HexFormat;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class ModeAes {
    static void cetak(String judul, byte[] data) {
        System.out.println(judul + ":");
        for (int i = 0; i < data.length; i += 16) {
            System.out.println("  " + HexFormat.of().formatHex(data, i, i + 16));
        }
    }

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        // 16 byte; contoh saja, kunci asli harus acak
        SecretKeySpec kunci = new SecretKeySpec(
                "contoh-kunci-16b".getBytes(StandardCharsets.US_ASCII), "AES");
        byte[] pesan = "TRANSFER 1000000".repeat(2).getBytes(StandardCharsets.US_ASCII);

        Cipher ecb = Cipher.getInstance("AES/ECB/PKCS5Padding");
        ecb.init(Cipher.ENCRYPT_MODE, kunci);
        cetak("ECB", ecb.doFinal(pesan));

        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);
        Cipher cbc = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cbc.init(Cipher.ENCRYPT_MODE, kunci, new IvParameterSpec(iv));
        byte[] sandi = cbc.doFinal(pesan);
        cetak("CBC", sandi);

        cbc.init(Cipher.DECRYPT_MODE, kunci, new IvParameterSpec(iv));
        System.out.println("Dekripsi: " + new String(cbc.doFinal(sandi), StandardCharsets.US_ASCII));
    }
    // --8<-- [end:utama]
}
