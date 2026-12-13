# LFSR: Pembangkit Sederhana

!!! tip "Bahasa sederhananya"
    LFSR adalah mesin kecil pembuat deretan bit: **geser** isinya, lalu isi tempat kosong dengan hasil campuran dua bit.

**LFSR** (*Linear Feedback Shift Register*) adalah deretan bit yang digeser. Bit baru dibuat dari XOR beberapa bit lama. Murah di perangkat keras, sehingga dulu sangat populer.

## LFSR 4 bit

Bit keluaran adalah bit paling kanan. Bit baru = bit ke-3 ⊕ bit ke-4, dimasukkan dari kiri.

| Langkah | Keadaan | Keluar | Bit baru |
|---|---|---|---|
| 1 | `1000` | 0 | 0 |
| 2 | `0100` | 0 | 0 |
| 3 | `0010` | 0 | 1 |
| 4 | `1001` | 1 | 1 |
| 5 | `1100` | 0 | 0 |
| 6 | `0110` | 0 | 1 |
| 7 | `1011` | 1 | 0 |
| 8 | `0101` | 1 | 1 |

Keadaan `1000` muncul lagi setelah **15** langkah, yaitu maksimum untuk 4 bit ($2^4 - 1$; keadaan `0000` tidak pernah keluar darinya).

## Mengapa lemah?

LFSR bersifat **linear**. Penyerang yang melihat $2n$ bit aliran dapat menyelesaikan persamaan untuk menemukan susunan LFSR sepanjang $n$ bit (algoritma **Berlekamp-Massey**).

Karena itu cipher aliran yang baik memerlukan operasi **tidak linear**. [ChaCha20](chacha20.md) mendapatkannya dari campuran penjumlahan dan XOR.

## Penjelasan

**Mengikuti langkah 1:** isi `1000`.

1. Bit paling kanan (`0`) keluar sebagai hasil.
2. Bit ke-3 dan ke-4 (`0` dan `0`) di-XOR, hasilnya `0`.
3. Semua bit bergeser ke kanan, hasil XOR masuk dari kiri: `0100`.

Ulangi terus. Kolom "Keluar" dari atas ke bawah membentuk aliran kuncinya.

**Periode** adalah banyaknya langkah sebelum keadaan awal muncul lagi. Setelah itu deretan yang sama terulang, sehingga periode harus sangat panjang.

Berikutnya: [Contoh Perhitungan](contoh.md).
