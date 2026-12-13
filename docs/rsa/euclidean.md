# Algoritma Euclidean

Cara cepat mencari **FPB** dua bilangan, dipakai untuk memeriksa apakah $e$ relatif prima dengan $\varphi$.

Aturannya:

$$
\text{FPB}(a, b) = \text{FPB}(b,\ a \bmod b), \qquad \text{FPB}(a, 0) = a
$$

## Contoh: FPB(1071, 462)

| $a$ | $b$ | $a = \text{hasil bagi} \times b + \text{sisa}$ |
|---|---|---|
| 1071 | 462 | $1071 = 2 \times 462 + 147$ |
| 462 | 147 | $462 = 3 \times 147 + 21$ |
| 147 | 21 | $147 = 7 \times 21 + 0$ |
| 21 | 0 | selesai, FPB = **21** |

Jumlah langkahnya sebanding dengan **banyaknya digit** bilangan, sehingga tetap cepat untuk bilangan ribuan bit.

Berikutnya: [Invers Modular](invers.md).
