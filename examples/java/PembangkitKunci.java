import java.security.SecureRandom;

public class PembangkitKunci {
    // --8<-- [start:kunci]
    private final SecureRandom acak = new SecureRandom();

    /** Satu bilangan acak (0..batas-1) untuk setiap karakter pesan. */
    public int[] buat(int panjang, int batas) {
        int[] kunci = new int[panjang];

        for (int i = 0; i < panjang; i++) {
            kunci[i] = acak.nextInt(batas);
        }

        return kunci;
    }
    // --8<-- [end:kunci]
}
