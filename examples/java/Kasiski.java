import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Kasiski {
    private static final String ALFABET = " ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private final VigenereCipher cipher = new VigenereCipher();

    // --8<-- [start:jarak]
    /** Jarak antara potongan teks yang muncul berulang. */
    List<Integer> cariJarak(String ciphertext, int panjang) {
        Map<String, Integer> terakhir = new HashMap<>(); // potongan -> posisi terakhir
        List<Integer> jarak = new ArrayList<>();

        for (int i = 0; i + panjang <= ciphertext.length(); i++) {
            String potongan = ciphertext.substring(i, i + panjang);

            // put() mengembalikan nilai lama, atau null jika belum ada
            Integer sebelumnya = terakhir.put(potongan, i);
            if (sebelumnya != null) {
                jarak.add(i - sebelumnya);
            }
        }

        return jarak;
    }
    // --8<-- [end:jarak]

    // --8<-- [start:panjang]
    int tebakPanjangKunci(List<Integer> jarak, int maksimum) {
        int terbaik = 2;
        double skorTerbaik = Double.NEGATIVE_INFINITY;

        for (int n = 2; n <= maksimum; n++) {
            final int pembagi = n;
            long habisDibagi = jarak.stream().filter(d -> d % pembagi == 0).count();

            // Kurangi bagian yang bisa terjadi karena kebetulan
            double skor = habisDibagi - (double) jarak.size() / n;

            if (skor > skorTerbaik) {
                skorTerbaik = skor;
                terbaik = n;
            }
        }

        return terbaik;
    }
    // --8<-- [end:panjang]

    // --8<-- [start:profil]
    private static final Path BERKAS_ACUAN = Path.of("..", "data", "teks_acuan.txt");

    /** Nilai kewajaran tiap karakter, dipelajari dari teks acuan. */
    Map<Character, Double> buatProfil() throws IOException {
        String teks = Files.readString(BERKAS_ACUAN, StandardCharsets.UTF_8)
                .toUpperCase(Locale.ROOT)
                .replaceAll("[^A-Z]+", " ")
                .strip();

        // +1 agar huruf yang tidak pernah muncul tidak bernilai nol
        double total = teks.length() + ALFABET.length();
        Map<Character, Double> profil = new HashMap<>();

        for (char huruf : ALFABET.toCharArray()) {
            long banyak = teks.chars().filter(c -> c == huruf).count();
            profil.put(huruf, Math.log((banyak + 1) / total));
        }

        return profil;
    }
    // --8<-- [end:profil]

    // --8<-- [start:subkunci]
    /** Huruf kunci yang membuat kelompok ini paling mirip bahasa acuan. */
    List<Character> kandidatSubkunci(String kelompok, Map<Character, Double> profil, int banyak) {
        Map<Character, Double> nilai = new HashMap<>();
        List<Character> huruf = new ArrayList<>();

        for (char k : ALFABET.toCharArray()) {
            // Satu kelompok = satu Caesar cipher
            String hasil = cipher.dekripsi(kelompok, String.valueOf(k));
            nilai.put(k, hasil.chars().mapToDouble(c -> profil.get((char) c)).sum());
            huruf.add(k);
        }

        huruf.sort(Comparator.comparing((Character k) -> nilai.get(k)).reversed());
        return huruf.subList(0, banyak);
    }
    // --8<-- [end:subkunci]

    // --8<-- [start:kombinasi]
    /** Semua kunci yang bisa disusun dari kandidat tiap posisi. */
    List<String> susunKombinasi(List<List<Character>> kandidat) {
        List<String> semua = new ArrayList<>(List.of(""));

        for (List<Character> pilihan : kandidat) {
            List<String> baru = new ArrayList<>();
            for (String awalan : semua) {
                for (char huruf : pilihan) {
                    baru.add(awalan + huruf);
                }
            }
            semua = baru;
        }

        return semua;
    }
    // --8<-- [end:kombinasi]

    // --8<-- [start:pecahkan]
    String pecahkan(String ciphertext) throws IOException {
        int n = tebakPanjangKunci(cariJarak(ciphertext, 3), 10);
        Map<Character, Double> profil = buatProfil();
        List<List<Character>> kandidat = new ArrayList<>();

        System.out.println("Perkiraan panjang kunci: " + n);

        for (int i = 0; i < n; i++) {
            // Ambil karakter ke-i, i+n, i+2n, dan seterusnya
            StringBuilder kelompok = new StringBuilder();
            for (int j = i; j < ciphertext.length(); j += n) {
                kelompok.append(ciphertext.charAt(j));
            }

            kandidat.add(kandidatSubkunci(kelompok.toString(), profil, 2));
            System.out.println("Kandidat huruf ke-" + (i + 1) + ": "
                    + kandidat.get(i).get(0) + " " + kandidat.get(i).get(1));
        }

        List<String> semua = susunKombinasi(kandidat);
        System.out.println("Kombinasi yang dicoba: " + semua.size());

        // Pilih kunci dengan persentase kata dikenal tertinggi
        DetektorBahasa detektor = new DetektorBahasa();
        String terbaik = semua.get(0);
        double nilaiTerbaik = -1;

        for (String kunci : semua) {
            double nilai = detektor.persentaseDikenal(cipher.dekripsi(ciphertext, kunci));
            if (nilai > nilaiTerbaik) {
                nilaiTerbaik = nilai;
                terbaik = kunci;
            }
        }

        return terbaik;
    }
    // --8<-- [end:pecahkan]

    // --8<-- [start:utama]
    static final String PESAN =
            "KEAMANAN DATA ADALAH HAL YANG SANGAT PENTING DALAM DUNIA DIGITAL "
            + "SETIAP PESAN YANG KITA KIRIM MELALUI JARINGAN BISA SAJA DIBACA OLEH "
            + "ORANG LAIN KARENA ITU PESAN YANG PENTING HARUS DIUBAH MENJADI SANDI "
            + "DENGAN SEBUAH KUNCI RAHASIA PENERIMA YANG MEMILIKI KUNCI YANG SAMA "
            + "DAPAT MEMBACA PESAN ITU KEMBALI SEDANGKAN ORANG LAIN HANYA MELIHAT "
            + "DERETAN HURUF YANG TIDAK BERMAKNA DENGAN BEGITU RAHASIA KITA TETAP "
            + "TERJAGA SELAMA KUNCI TERSEBUT TIDAK JATUH KE TANGAN YANG SALAH";

    public static void main(String[] args) throws IOException {
        Kasiski kasiski = new Kasiski();
        String ciphertext = kasiski.cipher.enkripsi(PESAN, "KUNCI"); // penyerang tidak tahu

        String kunci = kasiski.pecahkan(ciphertext);
        System.out.println("Kunci ditemukan: " + kunci);
        System.out.println(kasiski.cipher.dekripsi(ciphertext, kunci).substring(0, 64));
    }
    // --8<-- [end:utama]
}
