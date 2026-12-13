import java.util.Locale;

public class VigenereCipher {
    // --8<-- [start:alfabet]
    // Spasi di indeks 0, lalu A di indeks 1 sampai Z di indeks 26
    private static final String ALFABET = " ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    // --8<-- [end:alfabet]

    // --8<-- [start:kunci]
    private String siapkanKunci(String kunci) {
        String besar = kunci.toUpperCase(Locale.ROOT);

        if (besar.isEmpty() || !besar.chars().allMatch(c -> ALFABET.indexOf(c) >= 0)) {
            throw new IllegalArgumentException("Kunci harus berisi huruf A-Z atau spasi");
        }

        return besar;
    }
    // --8<-- [end:kunci]

    // --8<-- [start:enkripsi]
    public String enkripsi(String plaintext, String kunci) {
        String teks = plaintext.toUpperCase(Locale.ROOT);
        String k = siapkanKunci(kunci);
        StringBuilder ciphertext = new StringBuilder();
        int posisiKunci = 0;

        for (int i = 0; i < teks.length(); i++) {
            char huruf = teks.charAt(i);
            int indeks = ALFABET.indexOf(huruf);

            if (indeks == -1) { // di luar alfabet: dibiarkan, kunci tidak maju
                ciphertext.append(huruf);
                continue;
            }

            int geser = ALFABET.indexOf(k.charAt(posisiKunci));
            ciphertext.append(ALFABET.charAt(Math.floorMod(indeks + geser, ALFABET.length())));

            posisiKunci++;
            if (posisiKunci == k.length()) { // kunci habis, ulangi dari awal
                posisiKunci = 0;
            }
        }

        return ciphertext.toString();
    }
    // --8<-- [end:enkripsi]

    // --8<-- [start:dekripsi]
    public String dekripsi(String ciphertext, String kunci) {
        String teks = ciphertext.toUpperCase(Locale.ROOT);
        String k = siapkanKunci(kunci);
        StringBuilder plaintext = new StringBuilder();
        int posisiKunci = 0;

        for (int i = 0; i < teks.length(); i++) {
            char huruf = teks.charAt(i);
            int indeks = ALFABET.indexOf(huruf);

            if (indeks == -1) {
                plaintext.append(huruf);
                continue;
            }

            int geser = ALFABET.indexOf(k.charAt(posisiKunci));
            // dikurangi; floorMod menjaga hasil tidak negatif
            plaintext.append(ALFABET.charAt(Math.floorMod(indeks - geser, ALFABET.length())));

            posisiKunci++;
            if (posisiKunci == k.length()) {
                posisiKunci = 0;
            }
        }

        return plaintext.toString();
    }
    // --8<-- [end:dekripsi]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        VigenereCipher cipher = new VigenereCipher();
        String pesan = "Kriptografi penting untuk mata uang kripto!";
        String kunci = "kunci";

        String rahasia = cipher.enkripsi(pesan, kunci);

        System.out.println("Plaintext   : " + pesan);
        System.out.println("Ciphertext  : " + rahasia);
        System.out.println("Kunci benar : " + cipher.dekripsi(rahasia, kunci));
        System.out.println("Kunci salah : " + cipher.dekripsi(rahasia, "meja"));
    }
    // --8<-- [end:utama]
}
