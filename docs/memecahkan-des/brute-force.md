# Brute Force

!!! tip "Bahasa sederhananya"
    Mencoba semua kunci DES satu per satu. Jumlahnya sangat banyak bagi manusia, tetapi **tidak cukup banyak** bagi mesin khusus.

Brute force mencoba **semua kunci** tanpa peduli isi algoritmanya. Penyerang hanya butuh ciphertext dan cara mengenali hasil yang benar, misalnya sepotong plaintext yang diketahui.

## Ruang kunci DES

$$
2^{56} = 72.057.594.037.927.936 \approx 7{,}2 \times 10^{16}
$$

Rata-rata kunci ditemukan setelah separuhnya dicoba.

| Laju percobaan | Waktu mencoba seluruh $2^{56}$ |
|---|---|
| 1 juta per detik | sekitar 2.285 tahun |
| 1 miliar per detik | sekitar 2,3 tahun |
| 1.000 miliar per detik | sekitar 20 jam |

Percobaan antarkunci tidak saling bergantung, sehingga pekerjaan bisa dibagi ke ribuan chip.

## Sudah terbukti

- **1998:** *Deep Crack*, mesin khusus buatan Electronic Frontier Foundation (EFF), menemukan kunci DES dalam sekitar 56 jam.
- **1999:** Deep Crack bersama jaringan komputer sukarelawan *distributed.net* melakukannya dalam sekitar 22 jam.

## Mengapa bisa, padahal OTP tidak?

Kunci DES (56 bit) jauh lebih pendek daripada pesannya, jadi DES tidak memiliki [kerahasiaan sempurna](../memecahkan-otp/shannon.md). Dengan sedikit plaintext yang diketahui, hampir selalu hanya kunci yang benar yang cocok.

## Penjelasan

**Dari mana $2^{56}$?** Tiap bit kunci punya 2 pilihan. Dengan 56 bit, pilihannya $2 \times 2 \times \dots$ sebanyak 56 kali, yaitu sekitar 72 kuadriliun.

**Mengapa "rata-rata separuh"?** Seperti mencari satu kunci yang benar dari segantungan kunci: kadang ketemu di awal, kadang di akhir, rata-rata di tengah.

**Membaca tabel waktu:** yang berubah hanya kecepatan mesin. Algoritma DES tetap sama, tetapi komputer makin cepat tiap tahun, sehingga kunci yang dulu aman menjadi terlalu pendek.

Berikutnya: [Triple DES](triple-des.md).
