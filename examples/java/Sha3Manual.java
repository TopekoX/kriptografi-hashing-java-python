import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.stream.IntStream;

public class Sha3Manual {
    static final int RATE = 136; // byte; kapasitas 200 - 136 = 64 byte

    // --8<-- [start:permutasi]
    /** a berisi 25 lajur 64 bit; lajur (x, y) ada di indeks x + 5*y. */
    static void keccakF(long[] a) {
        int r = 1;
        for (int ronde = 0; ronde < 24; ronde++) {
            // theta: campur antar kolom
            long[] c = new long[5];
            for (int x = 0; x < 5; x++) {
                c[x] = a[x] ^ a[x + 5] ^ a[x + 10] ^ a[x + 15] ^ a[x + 20];
            }
            for (int i = 0; i < 25; i++) {
                a[i] ^= c[(i % 5 + 4) % 5] ^ Long.rotateLeft(c[(i % 5 + 1) % 5], 1);
            }

            // rho dan pi: putar bit lalu pindahkan lajur
            int x = 1, y = 0;
            long lajur = a[1];
            for (int t = 0; t < 24; t++) {
                int yBaru = (2 * x + 3 * y) % 5;
                x = y;
                y = yBaru;
                long simpan = a[x + 5 * y];
                a[x + 5 * y] = Long.rotateLeft(lajur, (t + 1) * (t + 2) / 2 % 64);
                lajur = simpan;
            }

            // chi: satu-satunya langkah tidak linear
            long[] b = a.clone();
            for (int i = 0; i < 25; i++) {
                int baris = i / 5 * 5;
                a[i] = b[i] ^ (~b[(i + 1) % 5 + baris] & b[(i + 2) % 5 + baris]);
            }

            // iota: konstanta ronde agar tiap ronde berbeda
            for (int j = 0; j < 7; j++) {
                r = ((r << 1) ^ ((r >> 7) * 0x71)) % 256;
                if ((r & 2) != 0) {
                    a[0] ^= 1L << ((1 << j) - 1);
                }
            }
        }
    }
    // --8<-- [end:permutasi]

    // --8<-- [start:spons]
    static byte[] sha3(byte[] data) {
        // padding: bit akhiran SHA-3, nol, lalu bit penutup
        byte[] isi = Arrays.copyOf(data, (data.length / RATE + 1) * RATE);
        isi[data.length] = 0x06;
        isi[isi.length - 1] |= (byte) 0x80;

        long[] a = new long[25];
        ByteBuffer masuk = ByteBuffer.wrap(isi).order(ByteOrder.LITTLE_ENDIAN);
        while (masuk.hasRemaining()) { // menyerap
            for (int i = 0; i < RATE / 8; i++) {
                a[i] ^= masuk.getLong();
            }
            keccakF(a);
        }

        ByteBuffer keluar = ByteBuffer.allocate(32).order(ByteOrder.LITTLE_ENDIAN);
        for (int i = 0; i < 4; i++) { // memeras
            keluar.putLong(a[i]);
        }
        return keluar.array();
    }
    // --8<-- [end:spons]

    static byte[] byteDari(String teks) {
        return teks.getBytes(StandardCharsets.UTF_8);
    }

    // --8<-- [start:utama]
    public static void main(String[] args) throws NoSuchAlgorithmException {
        System.out.println("SHA3-256(abc) = " + HexFormat.of().formatHex(sha3(byteDari("abc"))));
        MessageDigest pustaka = MessageDigest.getInstance("SHA3-256");
        boolean cocok = IntStream.range(0, 300).allMatch(n -> {
            byte[] data = byteDari("a".repeat(n));
            return Arrays.equals(sha3(data), pustaka.digest(data));
        });
        System.out.println("Cocok dengan pustaka (0-299 byte): " + cocok);
        BigInteger x = new BigInteger(1, sha3(byteDari("Halo")));
        BigInteger y = new BigInteger(1, sha3(byteDari("halo")));
        System.out.println("Bit berbeda Halo/halo: " + x.xor(y).bitCount() + " dari 256");
    }
    // --8<-- [end:utama]
}
