import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Faktorisasi {
    // --8<-- [start:faktor]
    static List<Long> faktorPrima(long n) {
        List<Long> faktor = new ArrayList<>();

        for (long pembagi = 2; pembagi <= n / pembagi; pembagi++) {
            while (n % pembagi == 0) { // ambil faktor yang sama sampai habis
                faktor.add(pembagi);
                n /= pembagi;
            }
        }

        if (n > 1) {
            faktor.add(n); // sisanya pasti prima
        }

        return faktor;
    }
    // --8<-- [end:faktor]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        for (long n : new long[] {210, 360, 6943, 1_000_000, 100_000_980_001_501L}) {
            String hasil = faktorPrima(n).stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(" x "));
            System.out.println(n + " = " + hasil);
        }
    }
    // --8<-- [end:utama]
}
