# Kuis

??? question "1. Berapa banyak kunci DES?"
    $2^{56}$.

??? question "2. Apakah brute force perlu memahami S-box?"
    Tidak. Ia hanya mencoba semua kunci.

??? question "3. Bagian DES mana yang menjadi sasaran kriptanalisis linear dan diferensial?"
    S-box, satu-satunya bagian non-linear.

??? question "4. Apa beda plaintext diketahui dan plaintext pilihan?"
    Pada yang pertama penyerang hanya memilikinya; pada yang kedua ia bisa menentukan isinya.

??? question "5. Mengapa dipakai Triple DES, bukan enkripsi dua kali?"
    Enkripsi ganda rentan terhadap *meet-in-the-middle*.

Berikutnya: [Implementasi Python](implementasi-python.md).
