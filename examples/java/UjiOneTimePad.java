public class UjiOneTimePad {
    // --8<-- [start:kunci_lain]
    /** Kunci yang membuat ciphertext terbaca sebagai pesanPalsu. */
    static int[] kunciUntuk(String ciphertext, String pesanPalsu) {
        String alfabet = OneTimePad.ALFABET;
        int[] kunci = new int[ciphertext.length()];

        for (int i = 0; i < kunci.length; i++) {
            kunci[i] = Math.floorMod(
                    alfabet.indexOf(ciphertext.charAt(i)) - alfabet.indexOf(pesanPalsu.charAt(i)),
                    alfabet.length());
        }

        return kunci;
    }
    // --8<-- [end:kunci_lain]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        OneTimePad otp = new OneTimePad();
        PembangkitKunci pembangkit = new PembangkitKunci();
        int ukuran = OneTimePad.ALFABET.length();

        // 1. Satu ciphertext bisa berasal dari pesan apa pun
        String sandi = otp.enkripsi("SERANG PAGI", pembangkit.buat(11, ukuran));

        for (String dugaan : new String[] {"SERANG PAGI", "MUNDUR SAJA"}) {
            System.out.println(otp.dekripsi(sandi, kunciUntuk(sandi, dugaan)));
        }

        // 2. Huruf tersebar rata
        String panjang = "A".repeat(27000);
        String hasil = otp.enkripsi(panjang, pembangkit.buat(panjang.length(), ukuran));

        long minimum = Long.MAX_VALUE;
        long maksimum = 0;
        for (char huruf : OneTimePad.ALFABET.toCharArray()) {
            long jumlah = hasil.chars().filter(c -> c == huruf).count();
            minimum = Math.min(minimum, jumlah);
            maksimum = Math.max(maksimum, jumlah);
        }
        System.out.println("Paling sedikit: " + minimum + " | paling banyak: " + maksimum);
    }
    // --8<-- [end:utama]
}
