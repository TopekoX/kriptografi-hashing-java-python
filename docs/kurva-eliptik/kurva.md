# Kurva Eliptik

!!! tip "Bahasa sederhananya"
    Kurva eliptik di sini hanyalah **kumpulan titik** yang memenuhi satu persamaan. Titik-titik itulah bahan baku kuncinya.

Kurva eliptik adalah himpunan titik $(x, y)$ yang memenuhi:

$$
y^2 = x^3 + ax + b
$$

ditambah satu titik khusus yang disebut **titik tak hingga** $O$.

Namanya berasal dari sejarah matematika; bentuknya **bukan elips**.

## Syarat

Kurva harus **tidak singular**, yaitu tanpa ujung runcing atau persilangan:

$$
4a^3 + 27b^2 \ne 0
$$

## Sifat penting

- **Simetris** terhadap sumbu x: jika $(x, y)$ ada di kurva, $(x, -y)$ juga.
- Garis lurus yang memotong kurva di dua titik akan memotongnya di **titik ketiga** (bisa berupa titik singgung atau $O$).

## Di atas bilangan modulo

Kriptografi tidak memakai bilangan real, melainkan hitungan **modulo prima** $p$:

$$
y^2 \equiv x^3 + ax + b \pmod p
$$

Bentuknya tidak lagi berupa garis lengkung, melainkan titik-titik yang tersebar, tetapi rumus penjumlahannya tetap berlaku.

## Parameter yang disepakati

| Parameter | Arti |
|---|---|
| $p, a, b$ | Kurva yang dipakai |
| $G$ | Titik awal (generator) |
| $n$ | Orde $G$: bilangan terkecil dengan $nG = O$ |

Semuanya **publik**. Dalam praktik dipakai kurva standar seperti **P-256**, **secp256k1** (Bitcoin, $a = 0$, $b = 7$), atau **Curve25519**. Jangan membuat kurva sendiri.

## Penjelasan

**Memeriksa apakah titik ada di kurva** $y^2 = x^3 + 2x + 2 \pmod{17}$, titik $(5, 1)$:

- Ruas kiri: $1^2 = 1$.
- Ruas kanan: $125 + 10 + 2 = 137$, dan $137 \bmod 17 = 1$.

Sama, jadi titik itu sah.

**Titik tak hingga $O$** adalah titik tambahan yang berperan seperti angka 0 pada penjumlahan.

**Orde $n$** adalah berapa kali $G$ harus dijumlahkan sampai kembali ke $O$, mirip satu putaran penuh pada jam.

Berikutnya: [Penjumlahan Titik](penjumlahan.md).
