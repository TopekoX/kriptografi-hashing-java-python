# Kuis

??? question "1. Apakah Diffie-Hellman mengenkripsi pesan?"
    Tidak. Ia hanya menyepakati rahasia bersama.

??? question "2. Nilai mana saja yang boleh dilihat penyadap?"
    $p$, $g$, $A$, dan $B$.

??? question "3. p = 11, g = 2, a = 3, b = 4. Berapa K?"
    $A = 8$, $B = 5$, $K = 5^3 \bmod 11 = 8^4 \bmod 11 = 4$.

??? question "4. Soal matematika apa yang melindunginya?"
    Logaritma diskret.

??? question "5. Mengapa g = 10 buruk untuk modulus 11?"
    Pangkatnya hanya menghasilkan 10 dan 1.

Berikutnya: [Implementasi Python](python-dasar.md).
