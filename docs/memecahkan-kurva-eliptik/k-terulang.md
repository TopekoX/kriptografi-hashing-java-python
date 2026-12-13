# Nilai k yang Terulang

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

Berikutnya: [Nilai k yang Bisa Ditebak](k-lemah.md).
