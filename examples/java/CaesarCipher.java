import java.util.Locale;

public class CaesarCipher {
    // --8<-- [start:alfabet]
    // Spasi ada di indeks 0, lalu A di indeks 1, B di indeks 2, dan seterusnya
    private static final String ALFABET = " ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final int KUNCI = 3;
    // --8<-- [end:alfabet]

    // --8<-- [start:enkripsi]
    public String enkripsi(String plaintext, int kunci) {
        StringBuilder ciphertext = new StringBuilder();
        String teks = plaintext.toUpperCase(Locale.ROOT);

        for (int i = 0; i < teks.length(); i++) {
            char huruf = teks.charAt(i);
            int indeks = ALFABET.indexOf(huruf);

            if (indeks == -1) { // karakter di luar alfabet dibiarkan
                ciphertext.append(huruf);
                continue;
            }

            int baru = Math.floorMod(indeks + kunci, ALFABET.length());
            ciphertext.append(ALFABET.charAt(baru));
        }

        return ciphertext.toString();
    }
    // --8<-- [end:enkripsi]

    // --8<-- [start:dekripsi]
    public String dekripsi(String ciphertext, int kunci) {
        StringBuilder plaintext = new StringBuilder();

        for (int i = 0; i < ciphertext.length(); i++) {
            char huruf = ciphertext.charAt(i);
            int indeks = ALFABET.indexOf(huruf);

            if (indeks == -1) {
                plaintext.append(huruf);
                continue;
            }

            // floorMod, bukan %, karena indeks - kunci bisa negatif
            int asal = Math.floorMod(indeks - kunci, ALFABET.length());
            plaintext.append(ALFABET.charAt(asal));
        }

        return plaintext.toString();
    }
    // --8<-- [end:dekripsi]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        CaesarCipher cipher = new CaesarCipher();
        String pesan = "Belajar kriptografi itu seru!";

        String rahasia = cipher.enkripsi(pesan, KUNCI);

        System.out.println("Plaintext : " + pesan);
        System.out.println("Ciphertext: " + rahasia);
        System.out.println("Dekripsi  : " + cipher.dekripsi(rahasia, KUNCI));
    }
    // --8<-- [end:utama]
}
