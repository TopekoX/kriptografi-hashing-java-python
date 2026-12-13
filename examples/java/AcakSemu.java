import java.util.ArrayList;
import java.util.List;

// Hanya untuk memahami cara kerja. JANGAN dipakai untuk membuat kunci.
public class AcakSemu {
    // --8<-- [start:tengah]
    static List<Integer> kuadratTengah(int seed, int banyak) {
        List<Integer> hasil = new ArrayList<>();
        int nilai = seed;

        for (int i = 0; i < banyak; i++) {
            String kuadrat = String.format("%08d", nilai * nilai); // selalu 8 digit
            nilai = Integer.parseInt(kuadrat.substring(2, 6));     // 4 digit di tengah
            hasil.add(nilai);
        }

        return hasil;
    }
    // --8<-- [end:tengah]

    // --8<-- [start:lcg]
    static List<Long> lcg(long seed, long a, long c, long m, int banyak) {
        List<Long> hasil = new ArrayList<>();
        long x = seed;

        for (int i = 0; i < banyak; i++) {
            x = (a * x + c) % m; // nilai baru dihitung dari nilai sebelumnya
            hasil.add(x);
        }

        return hasil;
    }
    // --8<-- [end:lcg]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        System.out.println("Kuadrat tengah     : " + kuadratTengah(1234, 8));
        System.out.println("Seed yang macet    : " + kuadratTengah(3792, 5));
        System.out.println("LCG periode pendek : " + lcg(1, 3, 0, 26, 9));
        System.out.println("LCG periode penuh  : " + lcg(1, 27, 7, 26, 9));
    }
    // --8<-- [end:utama]
}
