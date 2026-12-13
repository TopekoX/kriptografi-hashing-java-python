# Bukti Keanggotaan

!!! tip "Bahasa sederhananya"
    Untuk membuktikan satu data ada di pohon, Anda hanya perlu **beberapa hash pendamping**, bukan seluruh data.

Untuk membuktikan data ke-3 ada di pohon, cukup kirim **hash saudara** di sepanjang jalan ke akar.

| Tingkat | Saudara yang dikirim | Posisi |
|---|---|---|
| 0 | `713486` | kanan |
| 1 | `ebcd12` | kiri |
| 2 | `f71435` | kanan |

## Memeriksa

1. Hash data: `e8059f`.
2. Gabung dengan `713486` menjadi `5d58b7`.
3. Gabung `ebcd12` dengan `5d58b7` menjadi `cfe50b`.
4. Gabung dengan `f71435` menjadi `cabdcc`, **sama dengan akar**.

## Hemat sekali

Panjang bukti sekitar $\log_2 n$:

| Jumlah data | Hash yang dikirim |
|---|---|
| 1.000 | 10 |
| 1.000.000 | 20 |
| 1.000.000.000 | 30 |

!!! note
    Bukti hanya berarti jika **akar** diperoleh dari sumber yang dipercaya, misalnya ditandatangani atau tercatat di blockchain.

## Penjelasan

**Analogi:** membuktikan sebuah halaman ada di buku tersegel tanpa menyerahkan seluruh buku.

**Mengikuti pemeriksaan:** penerima punya datanya dan akar yang dipercaya. Ia menghitung naik tingkat demi tingkat memakai hash pendamping. Jika sampai di puncak hasilnya sama dengan akar, data itu memang ada.

$\log_2 n$ berarti berapa kali $n$ bisa dibagi dua sampai menjadi 1. Untuk sejuta data, sekitar 20 kali.

Berikutnya: [Di Dunia Nyata](penerapan.md).
