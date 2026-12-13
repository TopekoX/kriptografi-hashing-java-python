# Tanda Tangan RSA

!!! tip "Bahasa sederhananya"
    Versi paling sederhana tanda tangan RSA ternyata **bisa dipalsukan**. Halaman ini menunjukkan caranya.

Secara matematis, RSA dibalik: menandatangani memakai $d$, memeriksa memakai $e$.

$$
s = m^d \bmod n \qquad m \stackrel{?}{=} s^e \bmod n
$$

Versi "polos" ini **bisa dipalsukan**.

## Pemalsuan 1: mengalikan

Dari dua tanda tangan sah, penyerang membuat yang ketiga:

$$
s_{a} \cdot s_{b} \equiv (a \cdot b)^d \pmod n
$$

Dengan $n = 2773$, tanda tangan 5 adalah 1044 dan tanda tangan 7 adalah 717. Hasil kalinya adalah tanda tangan sah untuk **35**, padahal 35 tidak pernah ditandatangani.

## Pemalsuan 2: dibalik

Pilih $s$ sembarang, lalu hitung $m = s^e \bmod n$. Pasangan $(m, s)$ lolos verifikasi. Penyerang tidak bisa memilih isi $m$, tetapi pemeriksanya tetap tertipu.

Solusinya: hash pesan, lalu beri **padding** yang teratur dan acak sebelum dipangkatkan.

## Penjelasan

**Pemalsuan dengan perkalian, analoginya:** Anda menandatangani cek bernilai 5 dan 7. Orang lain "menggabungkan" kedua tanda tangan dan mendapat tanda tangan sah untuk cek 35, yang tidak pernah Anda buat.

Ini terjadi karena perkalian tetap berlaku setelah dipangkatkan: $5^d \times 7^d = 35^d$.

**Solusinya** hash dan padding: angka yang ditandatangani menjadi acak dan berbentuk khusus, sehingga hasil perkaliannya tidak lagi berbentuk sah.

Berikutnya: [RSA-PSS](pss.md).
