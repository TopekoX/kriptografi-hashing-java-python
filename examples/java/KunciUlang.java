public class KunciUlang {
    // --8<-- [start:selisih]
    /** Kurangkan dua teks huruf demi huruf (modulo 27). */
    static String kurangi(String a, String b) {
        String alfabet = OneTimePad.ALFABET;
        StringBuilder hasil = new StringBuilder();

        for (int i = 0; i < Math.min(a.length(), b.length()); i++) {
            int selisih = alfabet.indexOf(a.charAt(i)) - alfabet.indexOf(b.charAt(i));
            hasil.append(alfabet.charAt(Math.floorMod(selisih, alfabet.length())));
        }

        return hasil.toString();
    }
    // --8<-- [end:selisih]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        OneTimePad otp = new OneTimePad();
        int[] kunci = new PembangkitKunci().buat(16, OneTimePad.ALFABET.length());

        String c1 = otp.enkripsi("SERANG PAGI HARI", kunci);
        String c2 = otp.enkripsi("KIRIM BEKAL SAJA", kunci); // SALAH: kunci dipakai ulang

        String selisih = kurangi(c1, c2); // sama dengan P1 - P2, kuncinya hilang
        String dugaan = "SERANG ";        // tebakan kata di pesan pertama

        for (int posisi = 0; posisi <= selisih.length() - dugaan.length(); posisi++) {
            String potongan = kurangi(dugaan, selisih.substring(posisi)); // P2 = P1 - selisih
            System.out.println("Posisi " + posisi + ": " + potongan);
        }
    }
    // --8<-- [end:utama]
}
