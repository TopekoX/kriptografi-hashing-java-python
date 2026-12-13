import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.Base64;
import java.util.List;

public class Sertifikat {
    static Signature pss() throws GeneralSecurityException {
        Signature s = Signature.getInstance("RSASSA-PSS");
        s.setParameter(new PSSParameterSpec(
                "SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
        return s;
    }

    // --8<-- [start:sertifikat]
    /** sampai: berlaku sampai tahun ini. ca: boleh menerbitkan sertifikat? */
    record Cert(String subjek, PublicKey publik, String penerbit, int sampai,
                boolean ca, byte[] ttd) {
        /** Bagian yang ditandatangani: semua kecuali tanda tangannya. */
        static byte[] isi(String subjek, PublicKey publik, String penerbit,
                          int sampai, boolean ca) {
            String kunci = Base64.getEncoder().encodeToString(publik.getEncoded());
            return (subjek + "|" + penerbit + "|" + sampai + "|" + ca + "|" + kunci)
                    .getBytes(StandardCharsets.UTF_8);
        }

        byte[] isi() {
            return isi(subjek, publik, penerbit, sampai, ca);
        }
    }

    static Cert terbitkan(String subjek, PublicKey publik, String penerbit,
                          PrivateKey kunciPenerbit, int sampai, boolean ca)
            throws GeneralSecurityException {
        Signature s = pss();
        s.initSign(kunciPenerbit);
        s.update(Cert.isi(subjek, publik, penerbit, sampai, ca));
        return new Cert(subjek, publik, penerbit, sampai, ca, s.sign());
    }
    // --8<-- [end:sertifikat]

    // --8<-- [start:periksa]
    /** rantai: [server, menengah..., akar] */
    static String periksa(List<Cert> rantai, List<PublicKey> akarDipercaya,
                          String nama, int tahun) throws GeneralSecurityException {
        if (!rantai.get(0).subjek().equals(nama)) {
            return "DITOLAK: nama tidak cocok";
        }
        for (int i = 0; i < rantai.size(); i++) {
            Cert c = rantai.get(i);
            Cert atas = rantai.get(Math.min(i + 1, rantai.size() - 1)); // akar: diri sendiri
            if (tahun > c.sampai()) {
                return "DITOLAK: kedaluwarsa";
            }
            if (!c.penerbit().equals(atas.subjek()) || !atas.ca()) {
                return "DITOLAK: penerbit bukan CA yang sah";
            }
            Signature s = pss();
            s.initVerify(atas.publik());
            s.update(c.isi());
            if (!s.verify(c.ttd())) {
                return "DITOLAK: tanda tangan salah";
            }
        }
        if (!akarDipercaya.contains(rantai.get(rantai.size() - 1).publik())) {
            return "DITOLAK: akar tidak dipercaya";
        }
        return "DITERIMA";
    }
    // --8<-- [end:periksa]

    // --8<-- [start:utama]
    public static void main(String[] args) throws GeneralSecurityException {
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
        kpg.initialize(2048);
        KeyPair kAkar = kpg.generateKeyPair(), kTengah = kpg.generateKeyPair();
        KeyPair kWeb = kpg.generateKeyPair(), kJahat = kpg.generateKeyPair();

        Cert akar = terbitkan("Akar", kAkar.getPublic(), "Akar", kAkar.getPrivate(), 2040, true);
        Cert tengah = terbitkan("Menengah", kTengah.getPublic(), "Akar",
                kAkar.getPrivate(), 2032, true);
        Cert web = terbitkan("toko.contoh", kWeb.getPublic(), "Menengah",
                kTengah.getPrivate(), 2027, false);
        List<PublicKey> percaya = List.of(akar.publik());
        List<Cert> rantai = List.of(web, tengah, akar);

        System.out.println("Sah              : " + periksa(rantai, percaya, "toko.contoh", 2026));
        System.out.println("Nama lain        : " + periksa(rantai, percaya, "bank.contoh", 2026));
        System.out.println("Tahun 2028       : " + periksa(rantai, percaya, "toko.contoh", 2028));

        Cert ubah = new Cert(web.subjek(), kJahat.getPublic(), web.penerbit(),
                web.sampai(), web.ca(), web.ttd());
        System.out.println("Kunci ditukar    : "
                + periksa(List.of(ubah, tengah, akar), percaya, "toko.contoh", 2026));

        Cert palsu = terbitkan("bank.contoh", kJahat.getPublic(), "toko.contoh",
                kWeb.getPrivate(), 2027, false);
        System.out.println("Diterbitkan server: "
                + periksa(List.of(palsu, web, tengah, akar), percaya, "bank.contoh", 2026));

        Cert akarPalsu = terbitkan("Akar", kJahat.getPublic(), "Akar",
                kJahat.getPrivate(), 2040, true);
        Cert webPalsu = terbitkan("toko.contoh", kJahat.getPublic(), "Akar",
                kJahat.getPrivate(), 2027, false);
        System.out.println("Akar buatan sendiri: "
                + periksa(List.of(webPalsu, akarPalsu), percaya, "toko.contoh", 2026));
    }
    // --8<-- [end:utama]
}
