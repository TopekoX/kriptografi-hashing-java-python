import java.util.ArrayList;
import java.util.List;

public class Prima {
    // --8<-- [start:naif]
    static boolean prima(long n) {
        if (n < 2) {
            return false;
        }
        if (n < 4) { // 2 dan 3
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }

        // Cukup coba pembagi ganjil sampai akar n (termasuk akarnya)
        for (long pembagi = 3; pembagi <= n / pembagi; pembagi += 2) {
            if (n % pembagi == 0) {
                return false;
            }
        }

        return true;
    }
    // --8<-- [end:naif]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        List<Integer> daftar = new ArrayList<>();
        for (int n = 0; n <= 50; n++) {
            if (prima(n)) {
                daftar.add(n);
            }
        }
        System.out.println("Prima sampai 50: " + daftar);

        for (long n : new long[] {25, 97, 6943, (1L << 31) - 1}) {
            System.out.println(n + " " + (prima(n) ? "prima" : "komposit"));
        }
    }
    // --8<-- [end:utama]
}
