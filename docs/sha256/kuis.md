# Kuis

??? question "1. Berapa ukuran blok SHA-256?"
    512 bit (64 byte).

??? question "2. Apa yang ditulis di 64 bit terakhir padding?"
    Panjang pesan asli dalam bit.

??? question "3. Berapa ronde per blok?"
    64.

??? question "4. Mengapa hasil ronde ditambahkan ke keadaan lama?"
    Agar fungsi kompresi tidak bisa dijalankan mundur.

??? question "5. Mengapa hash SHA-256 memungkinkan length extension?"
    Hash adalah keadaan dalam setelah blok terakhir.

Berikutnya: [Implementasi Python](implementasi-python.md).
