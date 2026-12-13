# Kuis

??? question "1. Apa tanda bahwa dua tanda tangan memakai k yang sama?"
    Nilai $r$-nya sama.

??? question "2. Jika k diketahui, apakah masih perlu memecahkan logaritma diskret?"
    Tidak. $d = (sk - z) r^{-1} \bmod n$.

??? question "3. Berapa kira-kira langkah untuk memecahkan kunci pada kurva 256 bit yang benar?"
    Sekitar $2^{128}$.

??? question "4. Pada kurva kecil (n = 19): r = 9, z₁ = 3, s₁ = 17, z₂ = 10, s₂ = 7. Berapa k?"
    $k = (3 - 10)(17 - 7)^{-1} = (-7) \cdot 2 \equiv 5 \pmod{19}$.

??? question "5. Dari soal 4, berapa d?"
    $d = (17 \cdot 5 - 3) \cdot 9^{-1} = 82 \cdot 17 \equiv 7 \pmod{19}$.

??? question "6. Mengapa kurva kuat saja tidak cukup?"
    Kunci atau nilai acak yang lemah tetap membocorkan rahasia.

Berikutnya: [Implementasi Python](implementasi-python.md).
