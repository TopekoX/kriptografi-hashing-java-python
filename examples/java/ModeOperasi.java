import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.HexFormat;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class ModeOperasi {
    // --8<-- [start:mode]
    /** mode: "CBC", "CFB", "OFB", atau "CTR". */
    static byte[] aes(String mode, int arah, byte[] data, byte[] kunci, byte[] iv)
            throws GeneralSecurityException {
        String padding = mode.equals("CBC") ? "PKCS5Padding" : "NoPadding";
        Cipher cipher = Cipher.getInstance("AES/" + mode + "/" + padding);
        cipher.init(arah, new SecretKeySpec(kunci, "AES"), new IvParameterSpec(iv));
        return cipher.doFinal(data);
    }
    // --8<-- [end:mode]

    // --8<-- [start:ubah]
    /** Penyerang mengubah ciphertext TANPA mengetahui kunci. */
    static byte[] balik(byte[] data, int posisi, String lama, String baru) {
        byte[] hasil = data.clone();
        for (int i = 0; i < lama.length(); i++) {
            hasil[posisi + i] ^= (byte) (lama.charAt(i) ^ baru.charAt(i));
        }
        return hasil;
    }
    // --8<-- [end:ubah]

    static String teks(byte[] data) {
        return new String(data, StandardCharsets.UTF_8);
    }

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        // contoh saja; kunci dan IV asli harus acak
        byte[] kunci = "contoh-kunci-16b".getBytes(StandardCharsets.UTF_8);
        byte[] iv = HexFormat.of().parseHex("000102030405060708090a0b0c0d0e0f");
        byte[] pesan = "KIRIM UANG 100 RIBU KE REKENING BUDI".getBytes(StandardCharsets.UTF_8);
        int enk = Cipher.ENCRYPT_MODE;
        int dek = Cipher.DECRYPT_MODE;

        for (String mode : new String[] {"CFB", "OFB", "CTR", "CBC"}) {
            byte[] sandi = aes(mode, enk, pesan, kunci, iv);
            System.out.println(mode + ": " + HexFormat.of().formatHex(sandi, 0, 16));
        }
        byte[] ctr = aes("CTR", enk, pesan, kunci, iv);
        System.out.println("CTR dibuka: " + teks(aes("CTR", dek, ctr, kunci, iv)));

        System.out.println("Mengubah ciphertext:");
        System.out.println("  CTR     : "
                + teks(aes("CTR", dek, balik(ctr, 11, "100", "999"), kunci, iv)));
        // Pada CBC, mengubah IV mengubah blok pertama plaintext
        byte[] cbc = aes("CBC", enk, pesan, kunci, iv);
        System.out.println("  CBC (IV): "
                + teks(aes("CBC", dek, cbc, kunci, balik(iv, 11, "100", "999"))));
    }
    // --8<-- [end:utama]
}
