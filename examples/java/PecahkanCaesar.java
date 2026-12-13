import java.util.Map;

public class PecahkanCaesar {
    // --8<-- [start:tebak]
    public int tebakKunci(String ciphertext, char hurufUmum) {
        Map<Character, Integer> frekuensi = new AnalisisFrekuensi().hitungFrekuensi(ciphertext);

        // Pencarian linear untuk nilai terbesar
        Map.Entry<Character, Integer> teratas = null;
        for (Map.Entry<Character, Integer> item : frekuensi.entrySet()) {
            if (teratas == null || item.getValue() > teratas.getValue()) {
                teratas = item;
            }
        }

        // Jarak dari huruf yang diperkirakan ke huruf yang terlihat
        String alfabet = CaesarCipher.ALFABET;
        return Math.floorMod(
                alfabet.indexOf(teratas.getKey()) - alfabet.indexOf(hurufUmum),
                alfabet.length());
    }
    // --8<-- [end:tebak]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        CaesarCipher cipher = new CaesarCipher();
        PecahkanCaesar pemecah = new PecahkanCaesar();
        String teks = AnalisisFrekuensi.TEKS;

        String rahasia = cipher.enkripsi(teks, 8);

        // 1. Menebak bahwa karakter tersering adalah spasi (meleset)
        System.out.println("Asumsi spasi, kunci: " + pemecah.tebakKunci(rahasia, ' '));

        // 2. Menebak bahwa karakter tersering adalah A (tepat)
        int kunci = pemecah.tebakKunci(rahasia, 'A');
        System.out.println("Asumsi A, kunci    : " + kunci);
        System.out.println(cipher.dekripsi(rahasia, kunci).substring(0, 49));

        // 3. Teks terlalu pendek: tebakan meleset
        System.out.println("Teks pendek, kunci : "
                + pemecah.tebakKunci(cipher.enkripsi("ZEBRA ZOO", 8), 'A'));
    }
    // --8<-- [end:utama]
}
