# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    Kita jalankan Diffie-Hellman dengan angka kecil agar bisa dihitung sendiri.

Parameter umum: $p = 23$, $g = 5$. Angka kecil hanya untuk belajar.

| Langkah | Alice | Bob |
|---|---|---|
| Rahasia | $a = 6$ | $b = 15$ |
| Dikirim | $A = 5^6 \bmod 23 = 8$ | $B = 5^{15} \bmod 23 = 19$ |
| Rahasia bersama | $19^6 \bmod 23 = 2$ | $8^{15} \bmod 23 = 2$ |

Keduanya memperoleh $K = 2$. Penyadap melihat $23, 5, 8, 19$.

Dengan angka sekecil ini, penyadap cukup mencoba semua pangkat. Karena itu dalam praktik $p$ minimal 2048 bit.

## Penjelasan

**Menghitung** $A = 5^6 \bmod 23$ bertahap, mengambil sisa di tiap langkah:

| Pangkat | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| Sisa mod 23 | 5 | 2 | 10 | 4 | 20 | **8** |

Cara yang sama memberi $B = 19$. Alice lalu memangkatkan 19 dengan 6, Bob memangkatkan 8 dengan 15, dan keduanya mendapat 2.

**Coba sendiri:** ganti $a = 4$ dan $b = 3$. Anda akan mendapat $A = 4$, $B = 10$, dan rahasia bersama $K = 18$.

Berikutnya: [Prima dan Akar Primitif](parameter.md).
