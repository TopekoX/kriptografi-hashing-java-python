import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.HexFormat;
import javax.crypto.Mac;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class TurunanKunci {
    static byte[] hmacSha(byte[] kunci, byte[] data) throws GeneralSecurityException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(kunci, "HmacSHA256"));
        return mac.doFinal(data);
    }

    // --8<-- [start:pbkdf2]
    static byte[] pbkdf2(byte[] sandi, byte[] salt, int putaran, int panjang)
            throws GeneralSecurityException {
        ByteArrayOutputStream hasil = new ByteArrayOutputStream();
        for (int nomor = 1; hasil.size() < panjang; nomor++) {
            byte[] u = hmacSha(sandi, ByteBuffer.allocate(salt.length + 4)
                    .put(salt).putInt(nomor).array());
            byte[] t = u.clone();
            for (int i = 1; i < putaran; i++) { // sengaja diperlambat
                u = hmacSha(sandi, u);
                for (int j = 0; j < t.length; j++) {
                    t[j] ^= u[j];
                }
            }
            hasil.writeBytes(t);
        }
        return Arrays.copyOf(hasil.toByteArray(), panjang);
    }

    /** Cara yang dipakai di aplikasi nyata. */
    static byte[] pbkdf2Pustaka(String sandi, byte[] salt, int putaran)
            throws GeneralSecurityException {
        PBEKeySpec spec = new PBEKeySpec(sandi.toCharArray(), salt, putaran, 256);
        return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                .generateSecret(spec).getEncoded();
    }
    // --8<-- [end:pbkdf2]

    // --8<-- [start:hkdf]
    /** RFC 5869: ekstrak, lalu kembangkan. */
    static byte[] hkdf(byte[] rahasia, byte[] salt, byte[] info, int panjang)
            throws GeneralSecurityException {
        byte[] prk = hmacSha(salt, rahasia);
        byte[] t = new byte[0];
        ByteArrayOutputStream hasil = new ByteArrayOutputStream();
        for (int i = 1; hasil.size() < panjang; i++) {
            t = hmacSha(prk, ByteBuffer.allocate(t.length + info.length + 1)
                    .put(t).put(info).put((byte) i).array());
            hasil.writeBytes(t);
        }
        return Arrays.copyOf(hasil.toByteArray(), panjang);
    }
    // --8<-- [end:hkdf]

    static byte[] byteDari(String teks) {
        return teks.getBytes(StandardCharsets.UTF_8);
    }

    static byte[] urut(int mulai, int n) {
        byte[] b = new byte[n];
        for (int i = 0; i < n; i++) {
            b[i] = (byte) (mulai + i);
        }
        return b;
    }

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        HexFormat hex = HexFormat.of();
        byte[] k = pbkdf2(byteDari("rahasia"), byteDari("garam-unik"), 100_000, 32);
        System.out.println("PBKDF2 : " + hex.formatHex(k));
        System.out.println("Cocok pustaka: " + Arrays.equals(k,
                pbkdf2Pustaka("rahasia", byteDari("garam-unik"), 100_000)));

        // vektor uji pertama RFC 5869
        byte[] ikm = new byte[22];
        Arrays.fill(ikm, (byte) 0x0b);
        System.out.println("HKDF   : " + hex.formatHex(hkdf(ikm, urut(0, 13), urut(0xf0, 10), 42)));

        byte[] induk = byteDari("rahasia bersama dari Diffie-Hellman");
        byte[] enk = hkdf(induk, byteDari("sesi-1"), byteDari("enkripsi"), 16);
        byte[] mac = hkdf(induk, byteDari("sesi-1"), byteDari("mac"), 16);
        System.out.println("Kunci enkripsi: " + hex.formatHex(enk));
        System.out.println("Kunci MAC     : " + hex.formatHex(mac));
        System.out.println("Sama          : " + Arrays.equals(enk, mac));
    }
    // --8<-- [end:utama]
}
