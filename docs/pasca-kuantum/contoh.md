# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    Dua gagasan utama bab ini dikerjakan dengan angka kecil: mencari periode, dan enkripsi "bergalat".

## Shor pada n = 21, a = 2

| $r$ | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| $2^r \bmod 21$ | 2 | 4 | 8 | 16 | 11 | **1** |

Periodenya 6. Karena genap: $\gcd(2^3 - 1, 21) = \gcd(7, 21) = 7$. Faktornya 7 dan 3.

## LWE dengan q = 97

Kunci privat $\vec s = (5, 9)$. Kunci publik dibuat dengan galat kecil:

| $\vec a_i$ | Galat | $b_i = \vec a_i \cdot \vec s + e_i \bmod 97$ |
|---|---|---|
| (12, 7) | +1 | 27 |
| (30, 41) | −1 | 33 |
| (8, 25) | 0 | 71 |
| (50, 3) | +1 | 84 |

**Enkripsi**: pilih baris 1, 2, dan 4. Maka $\vec u = (92, 51)$ dan jumlah $b$ adalah $27 + 33 + 84 \equiv 47$. Tambahkan $m \cdot 48$.

| Bit $m$ | $v$ | $d = v - \vec u \cdot \vec s \bmod 97$ | Terbaca |
|---|---|---|---|
| 0 | 47 | 1 | dekat 0, jadi **0** |
| 1 | 95 | 49 | dekat 48, jadi **1** |

Sisa 1 pada $d$ adalah jumlah galat baris terpilih: $+1 - 1 + 1 = 1$.

## Penjelasan

**Shor:** kalikan 2 berulang, ambil sisa bagi 21, sampai kembali ke 1. Enam langkah. Lalu satu hitungan FPB memberi faktornya. Bagian "mencari 6" inilah yang dipercepat komputer kuantum.

**LWE**, analoginya timbangan yang sedikit meleset. Dari banyak hasil timbang yang meleset, sulit menghitung berat asli tiap benda. Pemilik kunci tahu beratnya, sehingga bisa mengurangkan dan hanya menyisakan selisih kecil.

Jika sisa dekat 0 artinya bit 0; jika dekat 48 artinya bit 1.

Berikutnya: [Standar Baru](standar.md).
