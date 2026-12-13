import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class PemrosesFile {
    // --8<-- [start:baca]
    private static final Path BERKAS_KAMUS = Path.of("..", "data", "kata_indonesia.txt");

    public Set<String> bacaKata() {
        Set<String> kata = new HashSet<>();

        // try-with-resources menutup berkas secara otomatis
        try (BufferedReader pembaca =
                Files.newBufferedReader(BERKAS_KAMUS, StandardCharsets.UTF_8)) {
            String baris;

            // readLine() menghasilkan null di akhir berkas
            while ((baris = pembaca.readLine()) != null) {
                if (!baris.isBlank()) {
                    kata.add(baris.strip().toUpperCase(Locale.ROOT));
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Kamus tidak bisa dibaca: " + BERKAS_KAMUS, e);
        }

        return kata;
    }
    // --8<-- [end:baca]
}
