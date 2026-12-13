# Nilai k yang Terulang

!!! tip "Bahasa sederhananya"
    Tiap tanda tangan ECDSA butuh angka acak baru bernama $k$. Jika dipakai dua kali, **kunci privat bisa dihitung**.

Ingat rumus [ECDSA](../kurva-eliptik/ecdsa.md):

$$
r = x(kG) \bmod n, \qquad s = k^{-1}(z + rd) \bmod n
$$

Jika $k$ sama pada dua pesan, nilai $r$ juga **sama**. Ini langsung terlihat oleh siapa pun.

$$
s_1 = k^{-1}(z_1 + rd), \qquad s_2 = k^{-1}(z_2 + rd)
$$

Kurangkan keduanya, maka $d$ hilang:

$$
k = \frac{z_1 - z_2}{s_1 - s_2} \bmod n
$$

Setelah $k$ diketahui:

$$
d = \frac{s_1 k - z_1}{r} \bmod n
$$

Seluruhnya hanya hitungan biasa. Tidak ada logaritma diskret yang perlu dipecahkan.

!!! example "Kejadian nyata"
    Pada 2010 terungkap bahwa PlayStation 3 memakai nilai $k$ yang sama untuk semua tanda tangan, sehingga kunci privat penandatangannya bisa dihitung.

## Penjelasan

**Analogi persamaan sekolah:** satu persamaan dengan dua hal yang tidak diketahui ($k$ dan $d$) tidak bisa diselesaikan. Dua persamaan dengan dua hal yang sama bisa. Mengulang $k$ memberi penyerang persamaan kedua itu.

**Arti lambang:**

| Lambang | Isi | Diketahui penyerang? |
|---|---|---|
| $r, s$ | Tanda tangan | Ya |
| $z$ | Hash pesan | Ya |
| $k$ | Angka sekali pakai | Seharusnya tidak |
| $d$ | Kunci privat | Seharusnya tidak |

Tanda paling jelas adalah dua tanda tangan dengan nilai $r$ yang sama.

Berikutnya: [Nilai k yang Bisa Ditebak](k-lemah.md).
