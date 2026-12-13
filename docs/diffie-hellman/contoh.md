# Contoh Perhitungan

Parameter umum: $p = 23$, $g = 5$. Angka kecil hanya untuk belajar.

| Langkah | Alice | Bob |
|---|---|---|
| Rahasia | $a = 6$ | $b = 15$ |
| Dikirim | $A = 5^6 \bmod 23 = 8$ | $B = 5^{15} \bmod 23 = 19$ |
| Rahasia bersama | $19^6 \bmod 23 = 2$ | $8^{15} \bmod 23 = 2$ |

Keduanya memperoleh $K = 2$. Penyadap melihat $23, 5, 8, 19$.

Dengan angka sekecil ini, penyadap cukup mencoba semua pangkat. Karena itu dalam praktik $p$ minimal 2048 bit.

Berikutnya: [Prima dan Akar Primitif](parameter.md).
