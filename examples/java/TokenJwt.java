import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class TokenJwt {

    // --8<-- [start:base64]
    /** Base64 versi URL, tanpa tanda = di akhir. */
    static String b64(byte[] data) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(data);
    }

    static String bukaB64(String teks) {
        return new String(Base64.getUrlDecoder().decode(teks), StandardCharsets.UTF_8);
    }
    // --8<-- [end:base64]

    // --8<-- [start:buat]
    static String tanda(String isi, byte[] kunci) throws GeneralSecurityException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(kunci, "HmacSHA256"));
        return b64(mac.doFinal(isi.getBytes(StandardCharsets.UTF_8)));
    }

    static String buatToken(String klaim, byte[] kunci) throws GeneralSecurityException {
        String kepala = "{\"alg\":\"HS256\",\"typ\":\"JWT\"}";
        String isi = b64(kepala.getBytes(StandardCharsets.UTF_8))
                + "." + b64(klaim.getBytes(StandardCharsets.UTF_8));
        return isi + "." + tanda(isi, kunci);
    }
    // --8<-- [end:buat]

    // --8<-- [start:periksa]
    static String periksa(String token, byte[] kunci, long sekarang)
            throws GeneralSecurityException {
        String[] bagian = token.split("\\.", -1);
        if (bagian.length != 3) {
            return "bentuk salah";
        }
        // Algoritma ditentukan server, bukan dibaca dari token.
        String benar = tanda(bagian[0] + "." + bagian[1], kunci);
        if (!MessageDigest.isEqual(benar.getBytes(), bagian[2].getBytes())) {
            return "tanda tidak cocok";
        }
        // Di aplikasi nyata, baca JSON dengan pustaka, bukan regex.
        Matcher exp = Pattern.compile("\"exp\":(\\d+)").matcher(bukaB64(bagian[1]));
        if (!exp.find() || Long.parseLong(exp.group(1)) <= sekarang) {
            return "kedaluwarsa";
        }
        return "sah";
    }
    // --8<-- [end:periksa]

    // --8<-- [start:serang]
    /** Kunci pendek bisa ditebak tanpa menghubungi server sama sekali. */
    static String tebakKunci(String token, List<String> kamus) throws GeneralSecurityException {
        int titik = token.lastIndexOf('.');
        String isi = token.substring(0, titik), cap = token.substring(titik + 1);
        for (String kata : kamus) {
            if (tanda(isi, kata.getBytes(StandardCharsets.UTF_8)).equals(cap)) {
                return kata;
            }
        }
        return null;
    }
    // --8<-- [end:serang]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        byte[] kunci = "rahasia123".getBytes(StandardCharsets.UTF_8); // sengaja lemah
        String token = buatToken("{\"sub\":\"ani\",\"peran\":\"pelanggan\",\"exp\":2000}", kunci);
        String[] b = token.split("\\.");
        System.out.println("Token : " + token);
        System.out.println("Isi   : " + bukaB64(b[1]));
        System.out.println("Asli            : " + periksa(token, kunci, 1000));
        System.out.println("Lewat waktu     : " + periksa(token, kunci, 3000));

        String palsu = b64("{\"sub\":\"ani\",\"peran\":\"admin\",\"exp\":2000}"
                .getBytes(StandardCharsets.UTF_8));
        System.out.println("Isi diubah      : "
                + periksa(b[0] + "." + palsu + "." + b[2], kunci, 1000));

        String tanpaCap = b64("{\"alg\":\"none\",\"typ\":\"JWT\"}"
                .getBytes(StandardCharsets.UTF_8)) + "." + palsu + ".";
        System.out.println("Algoritma none  : " + periksa(tanpaCap, kunci, 1000));

        List<String> kamus = List.of("123456", "password", "rahasia", "rahasia123");
        System.out.println("Kunci ditemukan : " + tebakKunci(token, kamus));
    }
    // --8<-- [end:utama]
}
