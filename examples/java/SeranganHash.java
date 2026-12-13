import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;

public class SeranganHash {
    static final String[] KAMUS =
            {"123456", "password", "qwerty", "rahasia", "bismillah", "indonesia"};
    static final int JUMLAH_RANTAI = 600, PANJANG = 50;

    static String sha(String teks) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                    .digest(teks.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    // --8<-- [start:brute]
    /** Coba semua kata huruf kecil dengan panjang tertentu. */
    static String bruteForce(String sasaran, int panjang) {
        long total = (long) Math.pow(26, panjang);
        for (long n = 0; n < total; n++) {
            char[] huruf = new char[panjang];
            long sisa = n;
            for (int i = panjang - 1; i >= 0; i--, sisa /= 26) {
                huruf[i] = (char) ('a' + sisa % 26);
            }
            String kata = new String(huruf);
            if (sha(kata).equals(sasaran)) {
                return kata + ", percobaan ke-" + (n + 1);
            }
        }
        return null;
    }
    // --8<-- [end:brute]

    // --8<-- [start:kamus]
    static String seranganKamus(String sasaran, String salt) {
        for (String kata : KAMUS) {
            String kapital = Character.toUpperCase(kata.charAt(0)) + kata.substring(1);
            for (String calon : new String[] {kata, kapital, kata + "123"}) {
                if (sha(salt + calon).equals(sasaran)) {
                    return calon;
                }
            }
        }
        return null;
    }
    // --8<-- [end:kamus]

    // --8<-- [start:pelangi]
    /** Ubah hash kembali menjadi PIN 4 digit (BUKAN membalik hash). */
    static String reduksi(String h, int i) {
        return String.format("%04d", (Long.parseLong(h.substring(0, 12), 16) + i) % 10000);
    }

    static Map<String, List<String>> buatTabel() {
        Map<String, List<String>> tabel = new HashMap<>();
        for (int k = 0; k < JUMLAH_RANTAI; k++) {
            String awal = String.format("%04d", k * 16 % 10000);
            String x = awal;
            for (int i = 0; i < PANJANG; i++) {
                x = reduksi(sha(x), i);
            }
            tabel.computeIfAbsent(x, u -> new ArrayList<>()).add(awal); // ujung dan awal saja
        }
        return tabel;
    }

    static String cari(Map<String, List<String>> tabel, String sasaran) {
        for (int mulai = PANJANG - 1; mulai >= 0; mulai--) { // tebak posisinya di rantai
            String h = sasaran, x = "";
            for (int i = mulai; i < PANJANG; i++) {
                x = reduksi(h, i);
                h = sha(x);
            }
            for (String awal : tabel.getOrDefault(x, List.of())) { // telusuri dari awal
                String y = awal;
                for (int i = 0; i < PANJANG; i++) {
                    if (sha(y).equals(sasaran)) {
                        return y;
                    }
                    y = reduksi(sha(y), i);
                }
            }
        }
        return null;
    }
    // --8<-- [end:pelangi]

    // --8<-- [start:utama]
    public static void main(String[] args) {
        System.out.println("Brute force : " + bruteForce(sha("kopi"), 4));
        System.out.println("Kamus       : " + seranganKamus(sha("Rahasia"), ""));
        System.out.println("Dengan salt : " + seranganKamus(sha("x7Qp" + "Rahasia"), ""));
        System.out.println("Salt bocor  : " + seranganKamus(sha("x7Qp" + "Rahasia"), "x7Qp"));

        Map<String, List<String>> tabel = buatTabel();
        System.out.println("Rantai      : " + JUMLAH_RANTAI + " rantai, ujung berbeda: " + tabel.size());
        for (String pin : new String[] {"0042", "1234", "8080"}) {
            System.out.println("Tabel       : " + pin + " -> " + cari(tabel, sha(pin)));
        }
        int berhasil = 0;
        for (int n = 0; n < 10000; n += 50) {
            if (cari(tabel, sha(String.format("%04d", n))) != null) {
                berhasil++;
            }
        }
        System.out.println("Cakupan     : " + berhasil + " dari 200 contoh");
    }
    // --8<-- [end:utama]
}
