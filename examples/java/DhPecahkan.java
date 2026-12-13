public class DhPecahkan {
    // --8<-- [start:serang]
    /** Penyadap: cari rahasia Alice, lalu hitung rahasia bersama. */
    static long[] pecahkan(long p, long g, long publikA, long publikB) {
        long a = LogaritmaDiskret.logBabyGiant(g, publikA, p);
        return new long[] {a, LogaritmaDiskret.pangkatMod(publikB, a, p)};
    }
    // --8<-- [end:serang]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        long p = 10_000_019; // terlalu kecil!
        long g = 6;
        long a = 3_141_592;  // rahasia Alice
        long b = 2_718_281;  // rahasia Bob

        long publikA = LogaritmaDiskret.pangkatMod(g, a, p);
        long publikB = LogaritmaDiskret.pangkatMod(g, b, p);
        long[] hasil = pecahkan(p, g, publikA, publikB);

        System.out.println("Yang disadap          : A = " + publikA + " B = " + publikB);
        System.out.println("Rahasia Alice ditemukan: " + hasil[0]);
        System.out.println("Kunci menurut penyadap : " + hasil[1]);
        System.out.println("Kunci asli             : " + LogaritmaDiskret.pangkatMod(publikA, b, p));
    }
    // --8<-- [end:utama]
}
