import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class Pengantar {
    static byte[] xor(byte[] data, int kunci) {
        byte[] hasil = new byte[data.length];
        for (int i = 0; i < data.length; i++) {
            hasil[i] = (byte) (data[i] ^ kunci);
        }
        return hasil;
    }

    public static void main(String[] args) {
        String pesan = "Halo Bob";
        int kunci = 42; // hanya untuk demonstrasi, jangan dipakai di aplikasi nyata

        byte[] cipher = xor(pesan.getBytes(StandardCharsets.UTF_8), kunci);
        String hasil = new String(xor(cipher, kunci), StandardCharsets.UTF_8);

        System.out.println("Plaintext : " + pesan);
        System.out.println("Ciphertext: " + Base64.getEncoder().encodeToString(cipher));
        System.out.println("Dekripsi  : " + hasil);
    }
}
