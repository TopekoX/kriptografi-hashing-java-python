# Kuis

??? question "1. Apakah hash bisa didekripsi?"
    Tidak. Tidak ada kunci, dan banyak informasi masukan yang hilang.

??? question "2. Berapa karakter heksadesimal digest SHA-512?"
    $512 / 4 = 128$.

??? question "3. Mengapa tabrakan pasti ada?"
    Masukan jauh lebih banyak daripada kemungkinan keluaran.

??? question "4. Kira-kira berapa percobaan untuk menemukan tabrakan hash 64 bit?"
    Sekitar $2^{32}$, atau 4,3 miliar.

??? question "5. Mana yang lebih sulit: preimage kedua atau tabrakan?"
    Preimage kedua.

??? question "6. Algoritma mana yang tidak boleh dipakai lagi untuk tanda tangan digital?"
    MD5 dan SHA-1.

Berikutnya: [Implementasi Python](python-hash.md).
