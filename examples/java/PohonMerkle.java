import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.List;
import java.util.stream.IntStream;

public class PohonMerkle {
    // --8<-- [start:hash]
    static byte[] sha(int awalan, byte[]... bagian) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update((byte) awalan);
            for (byte[] b : bagian) {
                md.update(b);
            }
            return md.digest();
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    static byte[] daun(String data) {
        return sha(0x00, data.getBytes(StandardCharsets.UTF_8));
    }

    static byte[] gabung(byte[] kiri, byte[] kanan) {
        return sha(0x01, kiri, kanan); // awalan beda
    }
    // --8<-- [end:hash]

    // --8<-- [start:pohon]
    /** Semua tingkat pohon, dari daun sampai akar. */
    static List<List<byte[]>> bangun(List<String> data) {
        List<List<byte[]>> tingkat = new ArrayList<>();
        tingkat.add(data.stream().map(PohonMerkle::daun).toList());
        while (tingkat.get(tingkat.size() - 1).size() > 1) {
            List<byte[]> bawah = tingkat.get(tingkat.size() - 1);
            List<byte[]> atas = new ArrayList<>();
            for (int i = 0; i + 1 < bawah.size(); i += 2) {
                atas.add(gabung(bawah.get(i), bawah.get(i + 1)));
            }
            if (bawah.size() % 2 == 1) { // yang tanpa pasangan naik apa adanya
                atas.add(bawah.get(bawah.size() - 1));
            }
            tingkat.add(atas);
        }
        return tingkat;
    }
    // --8<-- [end:pohon]

    // --8<-- [start:bukti]
    record Langkah(boolean diKiri, byte[] hash) { }

    /** Hash saudara di sepanjang jalan menuju akar. */
    static List<Langkah> bukti(List<List<byte[]>> tingkat, int indeks) {
        List<Langkah> jalur = new ArrayList<>();
        for (List<byte[]> baris : tingkat.subList(0, tingkat.size() - 1)) {
            int saudara = indeks ^ 1;
            if (saudara < baris.size()) {
                jalur.add(new Langkah(saudara < indeks, baris.get(saudara)));
            }
            indeks /= 2;
        }
        return jalur;
    }

    static boolean periksa(String data, List<Langkah> jalur, byte[] akar) {
        byte[] h = daun(data);
        for (Langkah l : jalur) {
            h = l.diKiri() ? gabung(l.hash(), h) : gabung(h, l.hash());
        }
        return Arrays.equals(h, akar);
    }
    // --8<-- [end:bukti]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        List<String> data = List.of(
                "Ani->Budi:5", "Budi->Cici:2", "Cici->Dedi:1", "Dedi->Ani:4", "Eka->Ani:3");
        List<List<byte[]>> pohon = bangun(data);
        byte[] akar = pohon.get(pohon.size() - 1).get(0);
        for (int i = 0; i < pohon.size(); i++) {
            StringBuilder baris = new StringBuilder("Tingkat " + i + " :");
            for (byte[] h : pohon.get(i)) {
                baris.append(' ').append(HexFormat.of().formatHex(h, 0, 3));
            }
            System.out.println(baris);
        }

        List<Langkah> jalur = bukti(pohon, 2);
        System.out.println("Panjang bukti : " + jalur.size());
        System.out.println("Data asli     : " + periksa(data.get(2), jalur, akar));
        System.out.println("Data diubah   : " + periksa("Cici->Dedi:100", jalur, akar));

        List<List<byte[]>> besar = bangun(
                IntStream.range(0, 1_000_000).mapToObj(i -> "data-" + i).toList());
        System.out.println("Sejuta data, panjang bukti: " + bukti(besar, 123456).size());
    }
    // --8<-- [end:utama]
}
