# Kesalahan Penerapan

Kebanyakan keberhasilan menyerang RSA tidak memerlukan faktorisasi yang hebat, melainkan memanfaatkan cara pakai yang keliru.

## Prima yang dipakai bersama

Jika dua kunci memakai satu prima yang sama, FPB kedua modulusnya langsung membongkarnya:

$$
\text{FPB}(n_1, n_2) = p
$$

[Algoritma Euclidean](../rsa/euclidean.md) sangat cepat, bahkan untuk 2048 bit. Penelitian pada 2012 menemukan banyak kunci di internet bermasalah seperti ini, umumnya karena perangkat membuat kunci saat sumber acaknya masih lemah.

## Eksponen kecil tanpa padding

Dengan $e = 3$ dan pesan pendek, $m^3$ bisa lebih kecil daripada $n$. Operasi modulo tidak pernah terjadi:

$$
c = m^3 \quad\Rightarrow\quad m = \sqrt[3]{c}
$$

Penyerang cukup menghitung akar pangkat tiga biasa.

## Ringkasan pencegahan

| Kesalahan | Pencegahan |
|---|---|
| Prima kecil | Modulus minimal 2048 bit |
| Prima berdekatan | Pilih $p$ dan $q$ acak secara terpisah |
| Prima dipakai bersama | Sumber acak yang baik (`secrets`, `SecureRandom`) |
| Tanpa padding | Selalu pakai [OAEP](../rsa/hibrida.md) |
| Membuat RSA sendiri | Pakai pustaka yang teruji |

Berikutnya: [Seberapa Aman RSA?](keamanan.md).
