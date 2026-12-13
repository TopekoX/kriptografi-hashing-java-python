import java.util.Arrays;

public class AnalisisSbox {
    // Hanya S-box nomor 1 dan 5 yang dipakai pada contoh ini
    static final int[][] S1 = {
            {14, 4, 13, 1, 2, 15, 11, 8, 3, 10, 6, 12, 5, 9, 0, 7},
            {0, 15, 7, 4, 14, 2, 13, 1, 10, 6, 12, 11, 9, 5, 3, 8},
            {4, 1, 14, 8, 13, 6, 2, 11, 15, 12, 9, 7, 3, 10, 5, 0},
            {15, 12, 8, 2, 4, 9, 1, 7, 5, 11, 3, 14, 10, 0, 6, 13},
    };

    static final int[][] S5 = {
            {2, 12, 4, 1, 7, 10, 11, 6, 8, 5, 3, 15, 13, 0, 14, 9},
            {14, 11, 2, 12, 4, 7, 13, 1, 5, 0, 15, 10, 3, 9, 8, 6},
            {4, 2, 1, 11, 10, 13, 7, 8, 15, 9, 12, 5, 6, 3, 0, 14},
            {11, 8, 12, 7, 1, 14, 2, 13, 6, 15, 0, 9, 10, 4, 5, 3},
    };

    // --8<-- [start:sbox]
    static int s(int[][] kotak, int masukan) {
        int baris = ((masukan >> 4) & 0b10) | (masukan & 1);
        int kolom = (masukan >> 1) & 0b1111;
        return kotak[baris][kolom];
    }

    static int paritas(int nilai) {
        return Integer.bitCount(nilai) % 2; // XOR semua bit
    }
    // --8<-- [end:sbox]

    // --8<-- [start:linear]
    static int hitungLinear(int[][] kotak, int topengMasuk, int topengKeluar) {
        int cocok = 0;
        for (int x = 0; x < 64; x++) {
            if (paritas(x & topengMasuk) == paritas(s(kotak, x) & topengKeluar)) {
                cocok++;
            }
        }
        return cocok;
    }
    // --8<-- [end:linear]

    // --8<-- [start:diferensial]
    static int[] tabelSelisih(int[][] kotak, int selisihMasuk) {
        int[] jumlah = new int[16];
        for (int x = 0; x < 64; x++) {
            jumlah[s(kotak, x) ^ s(kotak, x ^ selisihMasuk)]++;
        }
        return jumlah;
    }
    // --8<-- [end:diferensial]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        System.out.println("Linear S5     : " + hitungLinear(S5, 0b010000, 0b1111) + " dari 64");

        int[] jumlah = tabelSelisih(S1, 0x34);
        int terbesar = 0;
        for (int i = 1; i < jumlah.length; i++) {
            if (jumlah[i] > jumlah[terbesar]) {
                terbesar = i;
            }
        }
        System.out.println("Selisih S1    : " + Arrays.toString(jumlah));
        System.out.println("Paling sering : " + terbesar + " sebanyak " + jumlah[terbesar]);
    }
    // --8<-- [end:utama]
}
