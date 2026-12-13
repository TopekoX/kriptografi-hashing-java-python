# Kerahasiaan Sempurna Shannon

Claude Shannon merumuskan ***perfect secrecy***: melihat ciphertext **tidak mengubah** pengetahuan penyerang tentang pesan.

$$
P(M = m \mid C = c) = P(M = m)
$$

Dibaca: peluang pesannya $m$ **setelah** melihat ciphertext $c$ sama dengan peluangnya **sebelum** melihat.

## Contoh satu bit

Pesan berupa 1 bit: `1` berarti "serang", `0` berarti "bertahan". Penyerang sudah menduga peluang "serang" 90%.

Kunci 1 bit acak (0 atau 1, masing-masing 50%), dan $c = m \oplus k$.

| Pesan $m$ | Peluang $m$ | Kunci $k$ | $c = m \oplus k$ | Peluang gabungan |
|---:|---:|---:|---:|---:|
| 1 | 0,9 | 0 | 1 | 0,45 |
| 1 | 0,9 | 1 | 0 | 0,45 |
| 0 | 0,1 | 0 | 0 | 0,05 |
| 0 | 0,1 | 1 | 1 | 0,05 |

Misalkan penyerang menangkap $c = 0$:

$$
P(M = 1 \mid C = 0) = \frac{0{,}45}{0{,}45 + 0{,}05} = 0{,}9
$$

Tetap 90%. Ciphertext tidak memberi **informasi baru**.

## Syaratnya

Agar ini berlaku, banyaknya kunci harus **minimal sebanyak** kemungkinan pesan. Pada OTP, ruang pesan, ruang kunci, dan ruang ciphertext sama besar, dan setiap kunci sama mungkin. Ukuran yang sama saja tidak cukup; kuncinya juga harus acak merata.

Berikutnya: [Kelemahan dalam Praktik](kelemahan.md).
