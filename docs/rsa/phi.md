# Fungsi Phi Euler

!!! tip "Bahasa sederhananya"
    Phi menghitung **berapa banyak angka yang "tidak punya faktor sama"** dengan $n$. Angka inilah rahasia di balik RSA.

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

## Penjelasan

**Relatif prima** berarti satu-satunya pembagi bersamanya adalah 1. Contoh: 8 dan 3 relatif prima, sedangkan 8 dan 6 tidak (keduanya habis dibagi 2).

**Menghitung $\varphi(15)$** dengan dua cara. Cara manual: dari 1 sampai 15, coret kelipatan 3 dan 5, tersisa `1 2 4 7 8 11 13 14`, yaitu 8 angka. Cara pintas: $15 = 3 \times 5$, sehingga $(3-1)(5-1) = 8$.

Cara pintas hanya bisa dipakai oleh orang yang **tahu** bahwa 15 berasal dari 3 dan 5. Untuk angka raksasa, hanya pembuat kunci yang tahu.

Berikutnya: [Algoritma RSA](algoritma.md).
