# Kuis DES

??? question "1. Berapa ukuran blok dan kunci efektif DES?"
    Blok 64 bit, kunci efektif 56 bit.

??? question "2. Berapa ronde dan berapa ukuran tiap subkunci?"
    16 ronde, subkunci 48 bit.

??? question "3. Pada ronde Feistel, apa yang menjadi L baru?"
    $R$ lama.

??? question "4. S-box menerima 100101. Baris dan kolom berapa?"
    Baris `11` (3), kolom `0010` (2).

??? question "5. Apa bedanya enkripsi dan dekripsi DES?"
    Urutan subkuncinya dibalik.

??? question "6. Mengapa ECB berbahaya?"
    Blok yang sama menghasilkan ciphertext yang sama.

??? question "7. Pesan 13 byte diberi padding apa?"
    Tiga byte `03`, sehingga panjangnya 16.

??? question "8. Mengapa DES tidak aman?"
    Hanya ada $2^{56}$ kunci, bisa dicoba semuanya dengan perangkat khusus. Pada 1998 sebuah mesin memecahkannya dalam hitungan hari.

Berikutnya: [Implementasi Python](python-subkunci.md).
