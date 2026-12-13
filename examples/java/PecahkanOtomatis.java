public class PecahkanOtomatis {
    // --8<-- [start:pecahkan]
    public void pecahkan(String ciphertext) {
        CaesarCipher cipher = new CaesarCipher();
        DetektorBahasa detektor = new DetektorBahasa(); // kamus dibaca sekali saja

        for (int kunci = 0; kunci < CaesarCipher.ALFABET.length(); kunci++) {
            String hasil = cipher.dekripsi(ciphertext, kunci);

            // Hanya cetak hasil yang dikenali sebagai bahasa Indonesia
            if (detektor.teksIndonesia(hasil)) {
                System.out.println("Kunci " + kunci + ": " + hasil);
            }
        }
    }
    // --8<-- [end:pecahkan]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        new PecahkanOtomatis().pecahkan("CPBLYRKMPYDPYRKCLLDKQLULB");
    }
    // --8<-- [end:utama]
}
