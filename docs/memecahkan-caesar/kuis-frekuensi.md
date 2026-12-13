# Kuis Analisis Frekuensi

??? question "1. Mengapa analisis frekuensi berhasil pada Caesar cipher?"
    Setiap huruf selalu diganti dengan huruf yang sama, sehingga pola kemunculannya tetap terlihat.

??? question "2. Huruf apa yang biasanya paling sering dalam teks Indonesia? Dalam teks Inggris?"
    A untuk Indonesia, E untuk Inggris (tanpa menghitung spasi).

??? question "3. Alfabet A–Z (indeks 0–25), huruf teratas di ciphertext adalah M dan diperkirakan berasal dari E. Berapa kuncinya?"
    $(12 - 4) \bmod 26 = 8$.

??? question "4. Mengapa teks pendek menyulitkan analisis frekuensi?"
    Sampelnya terlalu kecil, sehingga frekuensinya bisa jauh berbeda dari pola bahasa.

??? question "5. Apa yang dimaksud kebocoran informasi?"
    Ciphertext masih mengungkap sifat plaintext, misalnya sebaran hurufnya.
