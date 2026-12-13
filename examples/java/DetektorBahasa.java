import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class DetektorBahasa {
    // --8<-- [start:siapkan]
    private static final int AMBANG = 60; // persen

    private final Set<String> kamus = new PemrosesFile().bacaKata();
    // --8<-- [end:siapkan]

    // --8<-- [start:hitung]
    private List<String> pisahKata(String teks) {
        List<String> hasil = new ArrayList<>();

        // Pisahkan pada apa pun yang bukan huruf A-Z
        for (String kata : teks.toUpperCase(Locale.ROOT).split("[^A-Z]+")) {
            if (!kata.isEmpty()) {
                hasil.add(kata);
            }
        }

        return hasil;
    }

    private int hitungKataDikenal(List<String> daftar) {
        int cocok = 0;

        for (String kata : daftar) {
            if (kamus.contains(kata)) {
                cocok++;
            }
        }

        return cocok;
    }
    // --8<-- [end:hitung]

    // --8<-- [start:klasifikasi]
    public double persentaseDikenal(String teks) {
        List<String> daftar = pisahKata(teks);

        if (daftar.isEmpty()) { // hindari pembagian dengan nol
            return 0.0;
        }

        // 100.0 membuat perhitungan memakai bilangan pecahan
        return 100.0 * hitungKataDikenal(daftar) / daftar.size();
    }

    public boolean teksIndonesia(String teks) {
        return persentaseDikenal(teks) >= AMBANG;
    }
    // --8<-- [end:klasifikasi]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        DetektorBahasa detektor = new DetektorBahasa();
        String[] contoh = {
            "Saya sedang belajar kriptografi di rumah.",
            "Pesan rahasia itu harus dijaga dengan kunci.",
            "The quick brown fox jumps over the lazy dog.",
            "XQZ PLMK WRTV",
        };

        for (String teks : contoh) {
            System.out.printf(Locale.ROOT, "%5.1f%%  %-5b  %s%n",
                    detektor.persentaseDikenal(teks), detektor.teksIndonesia(teks), teks);
        }
    }
    // --8<-- [end:utama]
}
