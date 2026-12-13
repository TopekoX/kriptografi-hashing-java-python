# Invers Modular

!!! tip "Bahasa sederhananya"
    Invers adalah "lawan" dari perkalian dalam hitungan sisa bagi: angka yang membuat hasilnya kembali menjadi 1.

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

## Penjelasan

**Bandingkan dengan hitungan biasa:** lawan dari mengali 7 adalah mengali $\frac{1}{7}$. Dalam modular tidak ada pecahan, jadi kita cari **bilangan bulat** penggantinya.

**Mencari invers 3 modulo 7** dengan mencoba satu per satu:

| $x$ | 1 | 2 | 3 | 4 | **5** |
|---|---|---|---|---|---|
| $3x \bmod 7$ | 3 | 6 | 2 | 5 | **1** |

Jadi inversnya 5. Pada RSA, kunci privat $d$ adalah invers dari $e$, sehingga halaman ini sebenarnya tentang **cara membuat kunci privat**.

Berikutnya: [Euclidean Diperluas](diperluas.md).
