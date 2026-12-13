import java.util.Random;

public class SeedLemah {
    // --8<-- [start:kunci]
    static int[] kunciDariSeed(long seed, int panjang) {
        // SALAH: kunci dari PRNG biasa ditentukan seluruhnya oleh seed
        Random acak = new Random(seed);
        int[] kunci = new int[panjang];

        for (int i = 0; i < panjang; i++) {
            kunci[i] = acak.nextInt(OneTimePad.ALFABET.length());
        }

        return kunci;
    }
    // --8<-- [end:kunci]

    // --8<-- [start:serang]
    static void cariSeed(String ciphertext, int batas) {
        OneTimePad otp = new OneTimePad();
        DetektorBahasa detektor = new DetektorBahasa();

        for (int seed = 0; seed < batas; seed++) {
            String hasil = otp.dekripsi(ciphertext, kunciDariSeed(seed, ciphertext.length()));

            if (detektor.teksIndonesia(hasil)) {
                System.out.println("Seed " + seed + ": " + hasil);
            }
        }
    }
    // --8<-- [end:serang]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        String pesan = "PESAN RAHASIA HARUS DIJAGA DENGAN KUNCI";
        String sandi = new OneTimePad().enkripsi(pesan, kunciDariSeed(4271, pesan.length()));

        System.out.println("Ciphertext: " + sandi);
        cariSeed(sandi, 10_000);
    }
    // --8<-- [end:utama]
}
