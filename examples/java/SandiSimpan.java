import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.HexFormat;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class SandiSimpan {
    static final int PUTARAN = 600_000;
    static final String[] DAFTAR_UMUM = {"123456", "password", "qwerty", "rahasia", "bismillah"};

    record Akun(byte[] salt, byte[] hash) { }

    static String sha(String teks) throws GeneralSecurityException {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                .digest(teks.getBytes(StandardCharsets.UTF_8)));
    }

    // --8<-- [start:simpan]
    static byte[] turunkan(String sandi, byte[] salt) throws GeneralSecurityException {
        PBEKeySpec spek = new PBEKeySpec(sandi.toCharArray(), salt, PUTARAN, 256);
        return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                .generateSecret(spek).getEncoded();
    }

    static Akun daftar(String sandi) throws GeneralSecurityException {
        byte[] salt = new byte[16]; // unik untuk tiap pengguna
        new SecureRandom().nextBytes(salt);
        return new Akun(salt, turunkan(sandi, salt));
    }

    static boolean masuk(String sandi, Akun akun) throws GeneralSecurityException {
        return MessageDigest.isEqual(turunkan(sandi, akun.salt()), akun.hash());
    }
    // --8<-- [end:simpan]

    // --8<-- [start:kamus]
    /** Serang hash SHA-256 polos dengan daftar kata sandi umum. */
    static String tebak(String hashBocor) throws GeneralSecurityException {
        for (String kata : DAFTAR_UMUM) {
            if (sha(kata).equals(hashBocor)) {
                return kata;
            }
        }
        return null;
    }
    // --8<-- [end:kamus]

    // --8<-- [start:berkas]
    static String sidikBerkas(Path lokasi) throws GeneralSecurityException, IOException {
        MessageDigest h = MessageDigest.getInstance("SHA-256");
        try (InputStream masukan = Files.newInputStream(lokasi)) {
            byte[] potongan = new byte[8192];
            for (int n; (n = masukan.read(potongan)) != -1; ) {
                h.update(potongan, 0, n);
            }
        }
        return HexFormat.of().formatHex(h.digest());
    }
    // --8<-- [end:berkas]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException, IOException {
        System.out.println("1. SHA-256 polos");
        String andi = sha("rahasia");
        String budi = sha("rahasia");
        System.out.println("   Sandi sama, hash sama : " + andi.equals(budi));
        System.out.println("   Hasil tebakan         : " + tebak(andi));

        System.out.println("2. PBKDF2 dengan salt");
        Akun a = daftar("rahasia");
        Akun b = daftar("rahasia");
        System.out.println("   Sandi sama, hash sama : " + MessageDigest.isEqual(a.hash(), b.hash()));
        System.out.println("   Sandi benar diterima  : " + masuk("rahasia", a));
        System.out.println("   Sandi salah diterima  : " + masuk("Rahasia", a));

        System.out.println("3. Keutuhan berkas");
        Path berkas = Path.of("contoh.txt");
        Files.writeString(berkas, "Laporan akhir tahun\n".repeat(1000));
        String awal = sidikBerkas(berkas);
        System.out.println("   SHA-256 : " + awal.substring(0, 32) + "...");
        Files.writeString(berkas, ".", StandardOpenOption.APPEND);
        System.out.println("   Masih sama setelah diubah: " + sidikBerkas(berkas).equals(awal));
    }
    // --8<-- [end:utama]
}
