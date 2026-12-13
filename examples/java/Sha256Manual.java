import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.stream.IntStream;

public class Sha256Manual {
    // --8<-- [start:konstanta]
    static int[] prima(int n) {
        return IntStream.iterate(2, k -> k + 1)
                .filter(k -> IntStream.rangeClosed(2, (int) Math.sqrt(k)).noneMatch(p -> k % p == 0))
                .limit(n).toArray();
    }

    /** 32 bit pertama bagian pecahan. */
    static int pecahan(double x) {
        return (int) (long) ((x % 1) * 4294967296.0);
    }

    static final int[] K = Arrays.stream(prima(64)).map(p -> pecahan(Math.cbrt(p))).toArray();
    static final int[] H0 = Arrays.stream(prima(8)).map(p -> pecahan(Math.sqrt(p))).toArray();
    // --8<-- [end:konstanta]

    // --8<-- [start:padding]
    /** Bit 1, deretan nol, lalu panjang pesan dalam bit (64 bit). */
    static byte[] padding(long panjang) {
        int nol = Math.floorMod(55 - panjang, 64);
        return ByteBuffer.allocate(1 + nol + 8)
                .put((byte) 0x80).position(1 + nol).putLong(panjang * 8).array();
    }
    // --8<-- [end:padding]

    // --8<-- [start:kompresi]
    static void kompresi(int[] h, byte[] data, int mulai) {
        int[] w = new int[64];
        ByteBuffer blok = ByteBuffer.wrap(data, mulai, 64);
        for (int i = 0; i < 16; i++) {
            w[i] = blok.getInt();
        }
        for (int i = 16; i < 64; i++) { // jadwal pesan
            int s0 = Integer.rotateRight(w[i - 15], 7) ^ Integer.rotateRight(w[i - 15], 18)
                    ^ (w[i - 15] >>> 3);
            int s1 = Integer.rotateRight(w[i - 2], 17) ^ Integer.rotateRight(w[i - 2], 19)
                    ^ (w[i - 2] >>> 10);
            w[i] = w[i - 16] + s0 + w[i - 7] + s1; // int otomatis modulo 2^32
        }

        int a = h[0], b = h[1], c = h[2], d = h[3], e = h[4], f = h[5], g = h[6], hh = h[7];
        for (int i = 0; i < 64; i++) { // 64 ronde
            int s1 = Integer.rotateRight(e, 6) ^ Integer.rotateRight(e, 11)
                    ^ Integer.rotateRight(e, 25);
            int ch = (e & f) ^ (~e & g);
            int t1 = hh + s1 + ch + K[i] + w[i];
            int s0 = Integer.rotateRight(a, 2) ^ Integer.rotateRight(a, 13)
                    ^ Integer.rotateRight(a, 22);
            int maj = (a & b) ^ (a & c) ^ (b & c);
            hh = g;
            g = f;
            f = e;
            e = d + t1;
            d = c;
            c = b;
            b = a;
            a = t1 + s0 + maj;
        }

        int[] hasil = {a, b, c, d, e, f, g, hh};
        for (int i = 0; i < 8; i++) {
            h[i] += hasil[i];
        }
    }
    // --8<-- [end:kompresi]

    static byte[] gabung(byte[]... bagian) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        for (byte[] b : bagian) {
            out.writeBytes(b);
        }
        return out.toByteArray();
    }

    // --8<-- [start:hash]
    static byte[] proses(int[] awal, byte[] data) {
        int[] h = awal.clone();
        for (int i = 0; i < data.length; i += 64) {
            kompresi(h, data, i);
        }
        ByteBuffer out = ByteBuffer.allocate(32);
        for (int x : h) {
            out.putInt(x);
        }
        return out.array();
    }

    static byte[] sha256(byte[] data) {
        return proses(H0, gabung(data, padding(data.length)));
    }
    // --8<-- [end:hash]

    // --8<-- [start:perpanjang]
    record Perpanjangan(byte[] lanjutan, byte[] tag) { }

    /** Lanjutkan hash TANPA mengetahui isi aslinya. */
    static Perpanjangan perpanjang(byte[] tag, int panjangAsli, byte[] tambahan) {
        byte[] sisipan = padding(panjangAsli);
        long total = panjangAsli + sisipan.length + tambahan.length;
        int[] h = new int[8]; // hash = keadaan dalam
        ByteBuffer.wrap(tag).asIntBuffer().get(h);
        return new Perpanjangan(gabung(sisipan, tambahan),
                proses(h, gabung(tambahan, padding(total))));
    }
    // --8<-- [end:perpanjang]

    static byte[] byteDari(String teks) {
        return teks.getBytes(StandardCharsets.UTF_8);
    }

    static void demoPerpanjang() {
        // --8<-- [start:serang]
        byte[] kunci = byteDari("rahasia-server"); // penyerang tidak tahu ini
        byte[] pesan = byteDari("jumlah=100");
        byte[] tag = sha256(gabung(kunci, pesan)); // "MAC" yang salah

        Perpanjangan p = perpanjang(tag, kunci.length + pesan.length, byteDari("&jumlah=999"));
        boolean diterima = Arrays.equals(sha256(gabung(kunci, pesan, p.lanjutan())), p.tag());
        System.out.println("Tag baru diterima server: " + diterima);
        // --8<-- [end:serang]
    }

    // --8<-- [start:utama]
    public static void main(String[] args) throws NoSuchAlgorithmException {
        System.out.printf("K[0] = %08x  H0[0] = %08x%n", K[0], H0[0]);
        System.out.println("SHA-256(abc) = " + HexFormat.of().formatHex(sha256(byteDari("abc"))));
        MessageDigest pustaka = MessageDigest.getInstance("SHA-256");
        boolean cocok = IntStream.range(0, 200).allMatch(n -> {
            byte[] data = byteDari("a".repeat(n));
            return Arrays.equals(sha256(data), pustaka.digest(data));
        });
        System.out.println("Cocok dengan pustaka (0-199 byte): " + cocok);
        demoPerpanjang();
    }
    // --8<-- [end:utama]
}
