# Brute Force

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

Berikutnya: [Triple DES](triple-des.md).
