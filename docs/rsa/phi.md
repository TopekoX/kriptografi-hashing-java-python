# Fungsi Phi Euler

Dua bilangan disebut **relatif prima** jika faktor persekutuan terbesarnya (FPB) adalah 1.

**Fungsi phi** $\varphi(n)$ adalah banyaknya bilangan dari 1 sampai $n$ yang relatif prima dengan $n$.

| $n$ | Bilangan yang relatif prima | $\varphi(n)$ |
|---|---|---|
| 5 | 1, 2, 3, 4 | 4 |
| 8 | 1, 3, 5, 7 | 4 |
| 7 | 1, 2, 3, 4, 5, 6 | 6 |

## Sifat yang dipakai RSA

Untuk bilangan prima $p$:

$$
\varphi(p) = p - 1
$$

Untuk hasil kali dua prima berbeda:

$$
\varphi(p \cdot q) = (p-1)(q-1)
$$

Jadi $\varphi(n)$ **mudah** dihitung jika $p$ dan $q$ diketahui. Tanpa keduanya, menghitungnya sama sulitnya dengan memfaktorkan $n$. Inilah pintu rahasia RSA.

## Teorema Euler

Jika $a$ dan $n$ relatif prima:

$$
a^{\varphi(n)} \equiv 1 \pmod n
$$

Teorema ini memperluas [teorema kecil Fermat](../aritmetika-modular/uji-prima.md), yang hanya berlaku untuk modulus prima.

Berikutnya: [Algoritma RSA](algoritma.md).
