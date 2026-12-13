# Enkripsi Berbasis Kisi

!!! tip "Bahasa sederhananya"
    Keamanannya berasal dari **persamaan yang sengaja dibuat sedikit salah**.

Intinya masalah **LWE** (*Learning With Errors*). Diberikan banyak persamaan seperti ini, carilah $\vec s$:

$$
b_i = \vec a_i \cdot \vec s + e_i \pmod q
$$

Tanpa galat $e_i$, cukup eliminasi Gauss. Dengan galat kecil, masalahnya menjadi sangat sulit, juga bagi komputer kuantum sejauh yang diketahui.

## Skema kecil (Regev)

| Bagian | Isi |
|---|---|
| Kunci privat | Vektor $\vec s$ |
| Kunci publik | Daftar $(\vec a_i, b_i)$ |
| Enkripsi bit $m$ | Jumlahkan sebagian baris acak menjadi $(\vec u, v)$, lalu $v \mathrel{+}= m \cdot q/2$ |
| Dekripsi | $d = v - \vec u \cdot \vec s$. Dekat $q/2$ berarti 1, dekat 0 berarti 0 |

Sisa galatnya kecil, sehingga tidak menggeser $d$ melewati batas. **ML-KEM** memakai gagasan yang sama dengan vektor polinomial agar kuncinya ringkas.

!!! warning
    Ukuran di bab ini ($n = 16$) sangat kecil dan sama sekali tidak aman.

## Penjelasan

**Bandingkan:**

- Tanpa galat: $2x + 3y = 13$ dan $x + y = 5$ langsung dipecahkan di bangku SMP.
- Dengan galat: ruas kanan boleh meleset 1. Sekarang banyak kemungkinan, dan pada ratusan variabel tidak bisa ditelusuri.

**Lambang** $\vec s$ (dengan panah) berarti daftar angka. $\vec a \cdot \vec s$ berarti kalikan berpasangan lalu jumlahkan: $(12,7) \cdot (5,9) = 60 + 63 = 123$.

**Kisi** adalah titik-titik teratur di ruang berdimensi banyak; mencari titik terdekat di sana diyakini sulit.

Berikutnya: [Kuis](kuis.md).
