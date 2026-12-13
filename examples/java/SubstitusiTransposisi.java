import java.math.BigInteger;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.IntStream;

public class SubstitusiTransposisi {
    static final String ALFABET = " ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    // --8<-- [start:substitusi]
    /** Huruf kata kunci (tanpa ulang) di depan, sisanya menyusul. */
    static String alfabetSandi(String kataKunci) {
        StringBuilder urut = new StringBuilder(" "); // spasi tidak diubah
        for (char h : (kataKunci.toUpperCase() + ALFABET.substring(1)).toCharArray()) {
            if (ALFABET.indexOf(h) > 0 && urut.indexOf(String.valueOf(h)) < 0) {
                urut.append(h);
            }
        }
        return urut.toString();
    }

    static String substitusi(String teks, String kataKunci, boolean buka) {
        String asal = buka ? alfabetSandi(kataKunci) : ALFABET;
        String tujuan = buka ? ALFABET : alfabetSandi(kataKunci);
        StringBuilder hasil = new StringBuilder();
        for (char h : teks.toUpperCase().toCharArray()) {
            int i = asal.indexOf(h);
            hasil.append(i < 0 ? h : tujuan.charAt(i));
        }
        return hasil.toString();
    }
    // --8<-- [end:substitusi]

    // --8<-- [start:transposisi]
    static int[] urutanKolom(String kunci) {
        return IntStream.range(0, kunci.length()).boxed()
                .sorted(Comparator.comparingInt(kunci::charAt)) // urutan stabil
                .mapToInt(Integer::intValue)
                .toArray();
    }

    /** Tulis per baris, baca per kolom sesuai urutan abjad kunci. */
    static String transposisi(String teks, String kunci) {
        StringBuilder hasil = new StringBuilder();
        for (int k : urutanKolom(kunci)) {
            for (int i = k; i < teks.length(); i += kunci.length()) {
                hasil.append(teks.charAt(i));
            }
        }
        return hasil.toString();
    }

    static String bukaTransposisi(String sandi, String kunci) {
        char[] hasil = new char[sandi.length()];
        int posisi = 0;
        for (int k : urutanKolom(kunci)) {
            for (int i = k; i < sandi.length(); i += kunci.length()) {
                hasil[i] = sandi.charAt(posisi++);
            }
        }
        return new String(hasil);
    }
    // --8<-- [end:transposisi]

    static String terurut(String teks) {
        char[] c = teks.toCharArray();
        Arrays.sort(c);
        return new String(c);
    }

    // --8<-- [start:utama]
    public static void main(String[] args) {
        String pesan = "SERANG BENTENG SAAT FAJAR";

        System.out.println("Alfabet asal : " + ALFABET.substring(1));
        System.out.println("Alfabet sandi: " + alfabetSandi("RAHASIA").substring(1));
        String s = substitusi(pesan, "RAHASIA", false);
        System.out.println("Substitusi   : " + s);
        System.out.println("Dibuka       : " + substitusi(s, "RAHASIA", true));

        String t = transposisi(pesan, "KUNCI");
        System.out.println("Transposisi  : " + t);
        System.out.println("Dibuka       : " + bukaTransposisi(t, "KUNCI"));
        System.out.println("Huruf sama   : " + terurut(t).equals(terurut(pesan)));

        BigInteger faktorial = IntStream.rangeClosed(1, 26)
                .mapToObj(BigInteger::valueOf)
                .reduce(BigInteger.ONE, BigInteger::multiply);
        System.out.println("Kunci substitusi: 26! = " + faktorial);
    }
    // --8<-- [end:utama]
}
