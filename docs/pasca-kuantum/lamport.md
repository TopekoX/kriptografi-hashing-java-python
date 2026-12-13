# Tanda Tangan Berbasis Hash

!!! tip "Bahasa sederhananya"
    Tanda tangan yang hanya memakai hash: untuk setiap bit, Anda **membuka salah satu dari dua amplop** yang sidiknya sudah diumumkan.

Skema **Lamport** (1979) hanya membutuhkan fungsi hash.

| Langkah | Cara |
|---|---|
| Kunci privat | 256 pasang nilai acak |
| Kunci publik | Hash dari setiap nilai itu |
| Menandatangani | Untuk tiap bit hash pesan, buka nilai ke-0 atau ke-1 |
| Memeriksa | Hash nilai yang dibuka, cocokkan dengan kunci publik |

Penyerang tidak bisa membuka nilai lain tanpa membalik hash, dan Shor tidak membantu untuk itu.

## Hanya sekali pakai

Tanda tangan kedua membuka separuh lain pada posisi yang bitnya berbeda. Makin sering dipakai, makin mudah dipalsukan. **SLH-DSA** mengatasinya dengan menyusun banyak kunci kecil seperti ini dalam pohon hash.

## Penjelasan

**Versi 3 bit.** Siapkan 3 pasang angka rahasia, umumkan hash keenamnya. Untuk menandatangani bit `101`:

| Pasangan | Bit | Yang dibuka |
|---|---|---|
| 1 | 1 | angka kedua |
| 2 | 0 | angka pertama |
| 3 | 1 | angka kedua |

Pemeriksa meng-hash angka yang dibuka dan mencocokkannya dengan pengumuman.

Sekali lagi menandatangani `010` akan membuka tiga sisanya, sehingga siapa pun bisa memalsukan apa saja. Karena itu sekali pakai.

Berikutnya: [Berbasis Kisi](lwe.md).
