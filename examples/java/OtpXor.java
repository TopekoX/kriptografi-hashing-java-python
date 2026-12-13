import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;

public class OtpXor {
    // --8<-- [start:xor]
    static byte[] xor(byte[] data, byte[] kunci) {
        if (kunci.length != data.length) {
            throw new IllegalArgumentException("Panjang kunci harus sama dengan panjang data");
        }

        byte[] hasil = new byte[data.length];
        for (int i = 0; i < data.length; i++) {
            hasil[i] = (byte) (data[i] ^ kunci[i]);
        }
        return hasil;
    }
    // --8<-- [end:xor]

    static String biner(byte[] data) {
        StringBuilder teks = new StringBuilder();
        for (byte b : data) {
            String bit = Integer.toBinaryString(b & 0xFF); // buang tanda negatif
            teks.append("0".repeat(8 - bit.length())).append(bit).append(' ');
        }
        return teks.toString().strip();
    }

    // --8<-- [start:utama]
    public static void main(String[] args) {
        byte[] pesan = "HALO".getBytes(StandardCharsets.US_ASCII);
        byte[] kunci = new byte[pesan.length]; // sepanjang pesan
        new SecureRandom().nextBytes(kunci);

        byte[] sandi = xor(pesan, kunci); // enkripsi
        byte[] asli = xor(sandi, kunci);  // dekripsi: operasi yang sama

        System.out.println("Pesan   : " + biner(pesan));
        System.out.println("Kunci   : " + biner(kunci));
        System.out.println("Sandi   : " + biner(sandi));
        System.out.println("Dekripsi: " + biner(asli) + " = "
                + new String(asli, StandardCharsets.US_ASCII));
    }
    // --8<-- [end:utama]
}
