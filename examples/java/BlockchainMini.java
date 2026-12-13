import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;

public class BlockchainMini {
    static final String NOL = "0".repeat(64);
    static final int SULIT = 4;

    // --8<-- [start:blok]
    record Blok(int nomor, String data, String sebelumnya, long nonce, String hash) { }

    static String hashBlok(int nomor, String data, String sebelumnya, long nonce)
            throws NoSuchAlgorithmException {
        String isi = nomor + "|" + data + "|" + sebelumnya + "|" + nonce;
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                .digest(isi.getBytes(StandardCharsets.UTF_8)));
    }

    /** Cari nonce sampai hash diawali SULIT angka nol. */
    static Blok tambang(int nomor, String data, String sebelumnya)
            throws NoSuchAlgorithmException {
        for (long nonce = 0; ; nonce++) {
            String h = hashBlok(nomor, data, sebelumnya, nonce);
            if (h.startsWith("0".repeat(SULIT))) {
                return new Blok(nomor, data, sebelumnya, nonce, h);
            }
        }
    }
    // --8<-- [end:blok]

    // --8<-- [start:periksa]
    static boolean periksa(List<Blok> rantai) throws NoSuchAlgorithmException {
        String sebelumnya = NOL;
        for (Blok b : rantai) {
            String h = hashBlok(b.nomor(), b.data(), b.sebelumnya(), b.nonce());
            if (!h.equals(b.hash()) || !b.sebelumnya().equals(sebelumnya)
                    || !h.startsWith("0".repeat(SULIT))) {
                return false;
            }
            sebelumnya = h;
        }
        return true;
    }
    // --8<-- [end:periksa]

    // --8<-- [start:utama]
    public static void main(String[] args) throws NoSuchAlgorithmException {
        List<Blok> rantai = new ArrayList<>();
        String[] isi = {"Awal", "Ani -> Budi 5", "Budi -> Cici 2"};
        String sebelumnya = NOL;
        for (int i = 0; i < isi.length; i++) {
            Blok blok = tambang(i, isi[i], sebelumnya);
            rantai.add(blok);
            sebelumnya = blok.hash();
            System.out.printf("Blok %d: nonce=%-7d hash=%s...%n",
                    i, blok.nonce(), blok.hash().substring(0, 20));
        }

        System.out.println("Rantai sah          : " + periksa(rantai));
        Blok lama = rantai.get(1);
        rantai.set(1, new Blok(1, "Ani -> Budi 500", lama.sebelumnya(), lama.nonce(), lama.hash()));
        System.out.println("Setelah data diubah : " + periksa(rantai));
        rantai.set(1, tambang(1, "Ani -> Budi 500", rantai.get(0).hash()));
        System.out.println("Blok 1 ditambang ulang: " + periksa(rantai));
    }
    // --8<-- [end:utama]
}
