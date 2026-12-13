import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SemuaKunci {
    // --8<-- [start:coba]
    /** Dekripsi dengan SEMUA kunci yang mungkin (hanya untuk 3 karakter). */
    static Set<String> semuaHasil(String ciphertext) {
        OneTimePad otp = new OneTimePad();
        int n = OneTimePad.ALFABET.length();
        Set<String> hasil = new HashSet<>();

        for (int a = 0; a < n; a++) {
            for (int b = 0; b < n; b++) {
                for (int c = 0; c < n; c++) {
                    hasil.add(otp.dekripsi(ciphertext, new int[] {a, b, c}));
                }
            }
        }

        return hasil;
    }
    // --8<-- [end:coba]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        String sandi = new OneTimePad().enkripsi("IBU", new int[] {5, 20, 11});

        Set<String> hasil = semuaHasil(sandi);
        List<String> kata = new PemrosesFile().bacaKata().stream()
                .filter(k -> k.length() == 3)
                .sorted()
                .toList();
        List<String> ditemukan = kata.stream().filter(hasil::contains).toList();

        System.out.println("Ciphertext        : " + sandi);
        System.out.println("Hasil berbeda     : " + hasil.size());
        System.out.println("Kata 3 huruf      : " + ditemukan.size() + " dari " + kata.size());
        System.out.println("Contoh            : " + String.join(" ", ditemukan.subList(0, 8)));
    }
    // --8<-- [end:utama]
}
