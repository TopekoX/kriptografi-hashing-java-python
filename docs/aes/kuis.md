# Kuis AES

??? question "1. Berapa ukuran blok AES?"
    128 bit (16 byte), untuk semua panjang kunci.

??? question "2. Berapa ronde pada AES-256?"
    14.

??? question "3. Ronde mana yang tidak memakai MixColumns?"
    Ronde terakhir.

??? question "4. Langkah mana yang memakai kunci?"
    AddRoundKey.

??? question "5. Byte 9A dicari di baris dan kolom berapa pada S-box?"
    Baris 9, kolom A.

??? question "6. Berapa hasil kali 2 untuk byte 80 (heksadesimal)?"
    `1B`: geser kiri meluap, lalu di-XOR dengan `1B`.

??? question "7. Berapa panjang IV untuk AES mode CBC dengan kunci 256 bit?"
    16 byte, mengikuti ukuran blok, bukan ukuran kunci.

Berikutnya: [Implementasi Python](python-sbox.md).
