# ECDSA: Tanda Tangan Digital

**Tanda tangan digital** membuktikan siapa pengirim pesan dan bahwa isinya tidak diubah.

| Tujuan | Memakai |
|---|---|
| Membuat tanda tangan | Kunci **privat pengirim** |
| Memeriksa tanda tangan | Kunci **publik pengirim** |

Tanda tangan **tidak menyembunyikan** pesan. Untuk merahasiakan, pesan dienkripsi terpisah.

## Membuat

Kunci privat $d$, kunci publik $Q = dG$, pesan $M$.

1. $z = \text{SHA-256}(M)$
2. Pilih $k$ acak, $1 \le k < n$
3. $r = x(kG) \bmod n$
4. $s = k^{-1}(z + r d) \bmod n$

Tanda tangan: pasangan $(r, s)$. Jika $r$ atau $s$ nol, ulangi dengan $k$ baru.

## Memeriksa

1. Pastikan $1 \le r, s < n$ dan $Q$ sah.
2. $u_1 = z s^{-1} \bmod n$, $u_2 = r s^{-1} \bmod n$
3. $(x, y) = u_1 G + u_2 Q$
4. Sah jika $r \equiv x \pmod n$.

## Mengapa berhasil?

$$
u_1 G + u_2 Q = (z + r d) s^{-1} G = kG
$$

!!! danger "Nilai k adalah titik lemah"
    $k$ harus **rahasia** dan **berbeda** pada setiap tanda tangan. Jika $k$ terpakai dua kali atau bisa ditebak, kunci privat dapat dihitung. Ini akan dibahas saat memecahkan ECC.

Berikutnya: [Kuis](kuis.md).
