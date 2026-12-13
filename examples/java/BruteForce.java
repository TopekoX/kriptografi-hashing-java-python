public class BruteForce {
    // --8<-- [start:pecahkan]
    public void pecahkan(String ciphertext) {
        CaesarCipher cipher = new CaesarCipher();

        // Ruang kunci hanya sebesar alfabet, jadi coba semuanya
        for (int kunci = 0; kunci < CaesarCipher.ALFABET.length(); kunci++) {
            System.out.printf("Kunci %2d: %s%n", kunci, cipher.dekripsi(ciphertext, kunci));
        }
    }
    // --8<-- [end:pecahkan]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        new BruteForce().pecahkan("CPBLYRKMPYDPYRKCLLDKQLULB");
    }
    // --8<-- [end:utama]
}
