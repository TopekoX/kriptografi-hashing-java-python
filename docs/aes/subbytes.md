# SubBytes

!!! tip "Bahasa sederhananya"
    Setiap byte ditukar dengan byte lain menurut satu tabel tetap. Ini seperti Caesar yang penggantinya **tidak berurutan** dan sangat teracak.

Setiap byte state diganti dengan byte lain lewat **satu** S-box berukuran 16 × 16. Masukan dan keluarannya sama-sama 8 bit.

Cara membacanya, untuk byte `53` (heksadesimal):

- digit pertama (4 bit atas), `5`, menentukan **baris**,
- digit kedua (4 bit bawah), `3`, menentukan **kolom**.

Isi baris 5 kolom 3 adalah `ED`, jadi `53` menjadi `ED`.

## Dari mana isinya?

Tidak seperti S-box DES, isi S-box AES punya rumus:

1. Cari **kebalikan perkalian** byte itu di Galois Field GF(2⁸) (`00` tetap `00`).
2. Kenakan **transformasi affine**: campurkan bit-bitnya dengan XOR, lalu XOR dengan `63`.

Langkah ini membuat AES sangat tahan terhadap [kriptanalisis linear](../memecahkan-des/linear.md) dan [diferensial](../memecahkan-des/diferensial.md).

## Penjelasan

**Byte ditulis dua digit heksadesimal** (00 sampai FF, yaitu 0 sampai 255). Digit pertama memilih baris, digit kedua memilih kolom, sehingga byte `53` dicari di baris 5, kolom 3.

**Mengapa tidak cukup menggeser saja?** Geseran bersifat teratur: jika tahu satu pasangan asli dan hasil, semua bisa ditebak. S-box dibuat tidak teratur agar pengetahuan tentang satu pasangan tidak membantu menebak yang lain.

Istilah **GF(2⁸)** adalah aturan berhitung khusus untuk byte: hasilnya selalu tetap satu byte. Anda tidak perlu menghitungnya untuk memahami alur; program menyimpan hasilnya sebagai tabel.

Berikutnya: [ShiftRows dan MixColumns](shift-mix.md).
