import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class AnalisisFrekuensi {
    // --8<-- [start:teks]
    static final String TEKS =
            "Kriptografi adalah ilmu untuk menjaga kerahasiaan pesan. Pengirim "
            + "mengubah pesan asli menjadi pesan sandi dengan sebuah kunci, lalu "
            + "penerima mengembalikannya dengan kunci yang sama. Tanpa kunci, orang "
            + "lain diharapkan tidak bisa membaca isinya.";
    // --8<-- [end:teks]

    // --8<-- [start:hitung]
    public Map<Character, Integer> hitungFrekuensi(String teks) {
        Map<Character, Integer> frekuensi = new LinkedHashMap<>();

        // Semua huruf dimulai dari nol
        for (char huruf : CaesarCipher.ALFABET.toCharArray()) {
            frekuensi.put(huruf, 0);
        }

        for (char huruf : teks.toUpperCase(Locale.ROOT).toCharArray()) {
            if (frekuensi.containsKey(huruf)) { // karakter lain diabaikan
                frekuensi.put(huruf, frekuensi.get(huruf) + 1);
            }
        }

        return frekuensi;
    }
    // --8<-- [end:hitung]

    // --8<-- [start:tampil]
    public void tampilkan(Map<Character, Integer> frekuensi, int jumlah) {
        List<Map.Entry<Character, Integer>> urut = new ArrayList<>(frekuensi.entrySet());
        urut.sort(Map.Entry.comparingByValue((a, b) -> b - a)); // terbesar dulu

        for (Map.Entry<Character, Integer> item : urut.subList(0, jumlah)) {
            String nama = item.getKey() == ' ' ? "spasi" : String.valueOf(item.getKey());
            System.out.printf("%-5s %3d %s%n", nama, item.getValue(), "#".repeat(item.getValue()));
        }
    }
    // --8<-- [end:tampil]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        AnalisisFrekuensi analisis = new AnalisisFrekuensi();

        System.out.println("Teks asli");
        analisis.tampilkan(analisis.hitungFrekuensi(TEKS), 8);

        System.out.println("\nSetelah dienkripsi dengan kunci 3");
        String rahasia = new CaesarCipher().enkripsi(TEKS, 3);
        analisis.tampilkan(analisis.hitungFrekuensi(rahasia), 8);
    }
    // --8<-- [end:utama]
}
