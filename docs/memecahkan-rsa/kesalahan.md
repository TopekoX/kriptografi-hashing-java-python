# Kesalahan Penerapan

!!! tip "Bahasa sederhananya"
    RSA biasanya tidak runtuh karena matematikanya, melainkan karena **dipakai sembarangan**.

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

## Penjelasan

**Prima bersama, contoh angka:** kunci pertama $n_1 = 47 \times 59 = 2773$, kunci kedua $n_2 = 47 \times 61 = 2867$. Penyerang menghitung FPB(2773, 2867) = 47 dalam beberapa langkah, lalu kedua kunci terbongkar.

**Pangkat kecil, contoh:** $e = 3$, pesan $m = 5$, dan $n$ sangat besar. Maka $c = 125$ tanpa pernah terkena modulo. Penyerang cukup menghitung akar pangkat tiga dari 125.

**Padding** (OAEP) menambahkan data acak sebelum dikunci, sehingga pesan pendek menjadi panjang dan pesan yang sama menghasilkan ciphertext berbeda.

Berikutnya: [Seberapa Aman RSA?](keamanan.md).
