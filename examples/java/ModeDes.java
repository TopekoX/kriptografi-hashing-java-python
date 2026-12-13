import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.HexFormat;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class ModeDes {
    static String perBlok(byte[] data) {
        StringBuilder teks = new StringBuilder();
        for (int i = 0; i < data.length; i += 8) {
            teks.append(HexFormat.of().formatHex(data, i, i + 8)).append(' ');
        }
        return teks.toString().strip();
    }

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        // 8 byte; contoh saja, kunci asli harus acak
        SecretKeySpec kunci = new SecretKeySpec("RAHASIA1".getBytes(StandardCharsets.US_ASCII), "DES");
        byte[] pesan = "TRANSFER".repeat(3).getBytes(StandardCharsets.US_ASCII);

        Cipher ecb = Cipher.getInstance("DES/ECB/PKCS5Padding");
        ecb.init(Cipher.ENCRYPT_MODE, kunci);
        System.out.println("ECB: " + perBlok(ecb.doFinal(pesan)));

        byte[] iv = new byte[8];
        new SecureRandom().nextBytes(iv);
        Cipher cbc = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cbc.init(Cipher.ENCRYPT_MODE, kunci, new IvParameterSpec(iv));
        byte[] sandi = cbc.doFinal(pesan);
        System.out.println("CBC: " + perBlok(sandi));

        cbc.init(Cipher.DECRYPT_MODE, kunci, new IvParameterSpec(iv));
        System.out.println("Dekripsi: " + new String(cbc.doFinal(sandi), StandardCharsets.US_ASCII));
    }
    // --8<-- [end:utama]
}
