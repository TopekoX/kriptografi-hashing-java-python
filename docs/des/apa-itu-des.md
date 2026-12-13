# Apa itu DES?

!!! tip "Bahasa sederhananya"
    **DES** adalah mesin pengacak yang menerima 8 byte data dan sebuah kunci, lalu mengeluarkan 8 byte yang tampak acak. Dengan kunci yang sama, hasil itu bisa dikembalikan.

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

## Penjelasan

**Istilah yang perlu dipahami dulu:**

| Istilah | Penjelasan sederhana |
|---|---|
| Bit | Angka 0 atau 1. Delapan bit = 1 byte = 1 huruf |
| Blok | Potongan data sekali olah, di sini 8 huruf |
| Ronde | Satu putaran pengacakan. DES mengulanginya 16 kali |
| Subkunci | "Kunci kecil" untuk satu ronde, dibuat dari kunci utama |

**Analogi:** mengocok kartu. Sekali kocok, susunannya masih bisa ditebak. Setelah 16 kali kocok dengan cara yang ditentukan kunci, susunannya tampak sama sekali acak. Bedanya dengan kartu sungguhan: pemilik kunci bisa memutar balik setiap kocokan.

Jika pesan hanya `HALO` (4 byte), sisanya diisi tambahan (*padding*) agar genap 8 byte.

Berikutnya: [Struktur Feistel](feistel.md).
