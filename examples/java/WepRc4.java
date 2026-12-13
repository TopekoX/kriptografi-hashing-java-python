import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HexFormat;

public class WepRc4 {
    // --8<-- [start:rc4]
    /** Stream cipher RC4. Sudah tidak aman; hanya untuk belajar. */
    static byte[] rc4(byte[] kunci, byte[] data) {
        int[] s = new int[256];
        for (int i = 0; i < 256; i++) {
            s[i] = i;
        }
        for (int i = 0, j = 0; i < 256; i++) {
            j = (j + s[i] + (kunci[i % kunci.length] & 0xff)) % 256;
            tukar(s, i, j);
        }

        byte[] hasil = new byte[data.length];
        for (int n = 0, i = 0, j = 0; n < data.length; n++) {
            i = (i + 1) % 256;
            j = (j + s[i]) % 256;
            tukar(s, i, j);
            hasil[n] = (byte) (data[n] ^ s[(s[i] + s[j]) % 256]);
        }
        return hasil;
    }

    static void tukar(int[] s, int i, int j) {
        int t = s[i];
        s[i] = s[j];
        s[j] = t;
    }
    // --8<-- [end:rc4]

    static byte[] xor(byte[] a, byte[] b) {
        byte[] hasil = new byte[Math.min(a.length, b.length)];
        for (int i = 0; i < hasil.length; i++) {
            hasil[i] = (byte) (a[i] ^ b[i]);
        }
        return hasil;
    }

    static byte[] byteDari(String teks) {
        return teks.getBytes(StandardCharsets.UTF_8);
    }

    // --8<-- [start:utama]
    public static void main(String[] args) {
        System.out.println("Uji RC4: " + HexFormat.of().withUpperCase()
                .formatHex(rc4(byteDari("Key"), byteDari("Plaintext"))));

        byte[] ivKunci = byteDari("\u0001\u0002\u0003kunci"); // IV 24 bit + kunci
        byte[] p1 = byteDari("PIN ATM saya 4821");
        byte[] p2 = byteDari("Halo selamat pagi");
        byte[] c1 = rc4(ivKunci, p1);
        byte[] c2 = rc4(ivKunci, p2); // IV terulang

        System.out.println("c1 XOR c2 = p1 XOR p2 : " + Arrays.equals(xor(c1, c2), xor(p1, p2)));
        System.out.println("Jika p2 diketahui, p1 : "
                + new String(xor(xor(c1, c2), p2), StandardCharsets.UTF_8));
    }
    // --8<-- [end:utama]
}
