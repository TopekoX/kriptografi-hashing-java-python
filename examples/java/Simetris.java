import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.HexFormat;

public class Simetris {
    static byte[] xor(byte[] data, byte[] kunci) {
        byte[] hasil = new byte[data.length];
        for (int i = 0; i < data.length; i++) {
            // Kunci diulang jika lebih pendek daripada data
            hasil[i] = (byte) (data[i] ^ kunci[i % kunci.length]);
        }
        return hasil;
    }

    static byte[] kunciAcak() {
        byte[] kunci = new byte[16]; // 16 byte = 128 bit
        new SecureRandom().nextBytes(kunci);
        return kunci;
    }

    public static void main(String[] args) {
        byte[] pesan = "Transfer Rp50.000 ke Bob".getBytes(StandardCharsets.UTF_8);
        byte[] kunci = kunciAcak();
        HexFormat hex = HexFormat.of();

        byte[] cipher = xor(pesan, kunci);           // enkripsi
        byte[] asli = xor(cipher, kunci);            // dekripsi dengan kunci yang SAMA
        byte[] salah = xor(cipher, kunciAcak());     // kunci lain

        System.out.println("Kunci         : " + hex.formatHex(kunci));
        System.out.println("Ciphertext    : " + hex.formatHex(cipher));
        System.out.println("Kunci benar   : " + new String(asli, StandardCharsets.UTF_8));
        System.out.println("Kunci salah   : " + hex.formatHex(salah));
    }
}
