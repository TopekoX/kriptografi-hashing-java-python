# Apa itu DES?

Cipher klasik terutama dipakai untuk keperluan militer. Pada 1970-an dunia bisnis, seperti bank dan mesin ATM, juga membutuhkan enkripsi standar. DES menjawab kebutuhan itu.

## Cipher blok

DES tidak memproses huruf satu per satu. Data diubah menjadi bit, dipotong menjadi **blok 64 bit** (8 byte), lalu tiap blok diubah menjadi blok ciphertext 64 bit.

| Ciri | Nilai |
|---|---|
| Ukuran blok | 64 bit |
| Ukuran kunci | 64 bit, hanya **56 bit** yang dipakai |
| Jumlah ronde | 16 |
| Subkunci | 16 buah, masing-masing 48 bit |

Delapan bit kunci yang tidak dipakai (bit ke-8, 16, 24, dan seterusnya) semula disediakan sebagai bit pemeriksa (*parity*).

## Gabungan substitusi dan permutasi

- **Substitusi** mengganti sekelompok bit dengan bit lain.
- **Permutasi** memindahkan posisi bit.

Keduanya diulang 16 kali, sehingga pola teks asli teraduk. [Analisis frekuensi](../memecahkan-caesar/analisis-frekuensi.md) huruf tidak lagi berlaku.

Operasinya sendiri sederhana: menyusun ulang bit, mencari di tabel, dan [XOR](../one-time-pad/xor.md).

Berikutnya: [Struktur Feistel](feistel.md).
