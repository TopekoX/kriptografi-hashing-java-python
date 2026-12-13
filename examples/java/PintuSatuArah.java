public class PintuSatuArah {
    // --8<-- [start:kunci]
    static long jumlahKunciSimetris(long n) {
        return n * (n - 1) / 2; // satu kunci untuk setiap pasangan
    }

    static long jumlahKunciAsimetris(long n) {
        return 2 * n; // satu pasang kunci per orang
    }
    // --8<-- [end:kunci]

    // --8<-- [start:faktor]
    /** Cari faktor terkecil n. Hasil: {p, q, banyak percobaan}. */
    static long[] faktorkan(long n) {
        long percobaan = 0;

        for (long d = 2; d * d <= n; d++) {
            percobaan++;
            if (n % d == 0) {
                return new long[] {d, n / d, percobaan};
            }
        }

        return new long[] {1, n, percobaan}; // n bilangan prima
    }
    // --8<-- [end:faktor]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        for (long n : new long[] {10, 1_000, 1_000_000}) {
            System.out.printf("%9d orang | simetris %12d | asimetris %8d%n",
                    n, jumlahKunciSimetris(n), jumlahKunciAsimetris(n));
        }

        System.out.println();
        long[][] pasangan = {
            {53, 131}, {1_009, 1_013}, {100_003, 100_019}, {10_000_019, 10_000_079}
        };

        for (long[] pq : pasangan) {
            long n = pq[0] * pq[1]; // arah mudah: satu perkalian

            long mulai = System.nanoTime();
            long[] hasil = faktorkan(n); // arah sulit
            double lama = (System.nanoTime() - mulai) / 1e9;

            System.out.printf("%d = %d x %d | percobaan: %d%n", n, hasil[0], hasil[1], hasil[2]);
            System.out.printf("  waktu: %.4f detik%n", lama);
        }
    }
    // --8<-- [end:utama]
}
