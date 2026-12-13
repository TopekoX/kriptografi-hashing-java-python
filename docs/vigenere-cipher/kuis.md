# Kuis

Soal hitungan memakai alfabet 26 huruf.

??? question "1. Apa beda utama Vigenère dan Caesar?"
    Vigenère memakai kata sebagai kunci, sehingga jarak geser berbeda-beda. Caesar memakai satu angka.

??? question "2. Enkripsi BELAJAR dengan kunci KUCING."
    `LYNIWGB`

??? question "3. Berapa jumlah kunci yang mungkin untuk panjang 4 huruf?"
    $26^4 = 456.976$.

??? question "4. Apa yang terjadi jika kuncinya hanya satu huruf?"
    Sama persis dengan Caesar cipher.

??? question "5. Mengapa pengulangan kunci menjadi kelemahan?"
    Pola berulang muncul di ciphertext, sehingga panjang kunci bisa diperkirakan.

Berikutnya: [Implementasi Python](python-enkripsi.md).
