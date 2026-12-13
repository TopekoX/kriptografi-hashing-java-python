# Algoritma Euclidean

!!! tip "Bahasa sederhananya"
    Cara kuno yang sangat cepat mencari **pembagi terbesar** dua bilangan: bagi, ambil sisanya, ulangi.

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

## Penjelasan

**Analogi ubin:** Anda ingin menutup lantai $1071 \times 462$ dengan ubin persegi sebesar mungkin tanpa memotong. Potong persegi $462 \times 462$ sebanyak mungkin, lalu ulangi pada sisa lantainya. Persegi terakhir yang pas adalah jawabannya: 21.

**Membaca tabel:** kolom $b$ pada satu baris menjadi kolom $a$ di baris berikutnya, dan sisa menjadi $b$ baru. Berhenti ketika sisa 0.

**Coba sendiri:** FPB(48, 18). Langkahnya $48 = 2 \times 18 + 12$, lalu $18 = 1 \times 12 + 6$, lalu $12 = 2 \times 6 + 0$. Jawabannya 6.

Berikutnya: [Invers Modular](invers.md).
