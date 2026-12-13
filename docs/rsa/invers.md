# Invers Modular

**Invers modular** dari $a$ terhadap $m$ adalah bilangan $x$ yang memenuhi:

$$
a \cdot x \equiv 1 \pmod m
$$

Contoh: invers 7 modulo 31 adalah 9, karena $7 \times 9 = 63 = 2 \times 31 + 1$.

Invers hanya ada jika $\text{FPB}(a, m) = 1$. Misalnya 6 tidak punya invers modulo 15.

## Cara mencarinya

| Cara | Waktu | Layak untuk RSA? |
|---|---|---|
| Coba semua $x$ | Sebanding dengan $m$ (eksponensial terhadap jumlah bit) | Tidak |
| Euclidean diperluas | Sebanding dengan jumlah bit $m$ | Ya |

Untuk $m$ berukuran 2048 bit, cara coba semua tidak akan pernah selesai.

Berikutnya: [Euclidean Diperluas](diperluas.md).
