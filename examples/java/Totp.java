import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class Totp {

    // --8<-- [start:hotp]
    /** Kode sekali pakai berbasis penghitung (RFC 4226). */
    static String hotp(byte[] rahasia, long penghitung, int digit) throws GeneralSecurityException {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(rahasia, "HmacSHA1"));
        byte[] h = mac.doFinal(ByteBuffer.allocate(8).putLong(penghitung).array());

        int awal = h[h.length - 1] & 0x0F; // 4 bit terakhir menunjuk posisi potong
        int angka = ByteBuffer.wrap(h, awal, 4).getInt() & 0x7FFFFFFF;
        int modulus = (int) Math.pow(10, digit);
        return String.format("%0" + digit + "d", angka % modulus);
    }
    // --8<-- [end:hotp]

    // --8<-- [start:totp]
    /** Penghitungnya adalah nomor jendela 30 detik (RFC 6238). */
    static String totp(byte[] rahasia, long waktu, int digit) throws GeneralSecurityException {
        return hotp(rahasia, waktu / 30, digit);
    }

    /** Terima juga jendela sebelum dan sesudahnya, karena jam bisa meleset. */
    static boolean periksa(byte[] rahasia, String kode, long waktu) throws GeneralSecurityException {
        boolean sah = false;
        for (int geser = -1; geser <= 1; geser++) {
            sah |= MessageDigest.isEqual(
                    totp(rahasia, waktu + geser * 30L, 6).getBytes(), kode.getBytes());
        }
        return sah;
    }
    // --8<-- [end:totp]

    // --8<-- [start:qr]
    /** Base32 tanpa padding; JDK tidak menyediakannya. */
    static String base32(byte[] data) {
        String abjad = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567";
        StringBuilder hasil = new StringBuilder();
        int penampung = 0, bit = 0;
        for (byte b : data) {
            penampung = (penampung << 8) | (b & 0xFF);
            bit += 8;
            while (bit >= 5) {
                hasil.append(abjad.charAt((penampung >> (bit - 5)) & 31));
                bit -= 5;
            }
        }
        if (bit > 0) {
            hasil.append(abjad.charAt((penampung << (5 - bit)) & 31));
        }
        return hasil.toString();
    }

    /** Teks yang biasanya diubah menjadi kode QR. */
    static String alamatOtpauth(byte[] rahasia, String akun, String penerbit) {
        return "otpauth://totp/" + penerbit + ":" + akun
                + "?secret=" + base32(rahasia) + "&issuer=" + penerbit;
    }
    // --8<-- [end:qr]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        // kunci uji resmi RFC, bukan untuk dipakai
        byte[] uji = "12345678901234567890".getBytes(StandardCharsets.US_ASCII);
        System.out.println("Uji RFC 6238  : " + totp(uji, 59, 8));
        System.out.println("Waktu 59      : " + totp(uji, 59, 6));
        System.out.println("Waktu 60      : " + totp(uji, 60, 6));

        String kode = totp(uji, 59, 6);
        System.out.println("Diperiksa 75  : " + periksa(uji, kode, 75));
        System.out.println("Diperiksa 125 : " + periksa(uji, kode, 125));
        System.out.println(alamatOtpauth(uji, "ani", "TokoContoh"));

        byte[] baru = new byte[20]; // kunci sungguhan selalu acak
        new SecureRandom().nextBytes(baru);
        String sekarang = totp(baru, System.currentTimeMillis() / 1000, 6);
        System.out.println("Kode sekarang : " + sekarang.length() + " digit");
    }
    // --8<-- [end:utama]
}
