import java.util.Arrays;
import java.util.Locale;

public class OneTimePad {
    // --8<-- [start:alfabet]
    // Spasi di indeks 0, lalu A sampai Z
    public static final String ALFABET = " ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    // --8<-- [end:alfabet]

    // --8<-- [start:sandi]
    private String geser(String teks, int[] kunci, int arah) {
        String besar = teks.toUpperCase(Locale.ROOT);

        if (kunci.length != besar.length()) {
            throw new IllegalArgumentException("Panjang kunci harus sama dengan panjang pesan");
        }

        StringBuilder hasil = new StringBuilder();
        for (int i = 0; i < besar.length(); i++) {
            int indeks = ALFABET.indexOf(besar.charAt(i));

            if (indeks == -1) {
                throw new IllegalArgumentException("Karakter di luar alfabet: " + besar.charAt(i));
            }

            int baru = Math.floorMod(indeks + arah * kunci[i], ALFABET.length());
            hasil.append(ALFABET.charAt(baru));
        }

        return hasil.toString();
    }

    public String enkripsi(String plaintext, int[] kunci) {
        return geser(plaintext, kunci, +1);
    }

    public String dekripsi(String ciphertext, int[] kunci) {
        return geser(ciphertext, kunci, -1);
    }
    // --8<-- [end:sandi]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        String pesan = "KRIPTOGRAFI PENTING UNTUK MATA UANG KRIPTO";
        int[] kunci = new PembangkitKunci().buat(pesan.length(), ALFABET.length());

        OneTimePad otp = new OneTimePad();
        String sandi = otp.enkripsi(pesan, kunci);

        System.out.println("Plaintext : " + pesan);
        System.out.println("Kunci     : " + Arrays.toString(Arrays.copyOf(kunci, 12)) + " ...");
        System.out.println("Ciphertext: " + sandi);
        System.out.println("Dekripsi  : " + otp.dekripsi(sandi, kunci));
    }
    // --8<-- [end:utama]
}
