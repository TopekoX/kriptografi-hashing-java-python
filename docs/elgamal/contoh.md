# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    Semua angka ElGamal pada satu tabel, dari membuat kunci sampai pesan terbuka.

Parameter: $p = 467$, $g = 2$. Kunci privat penerima $x = 127$.

| Langkah | Perhitungan | Hasil |
|---|---|---|
| Kunci publik | $h = 2^{127} \bmod 467$ | 132 |
| Acak pengirim | $k = 213$ | |
| $c_1$ | $2^{213} \bmod 467$ | 29 |
| $c_2$ | $100 \cdot 132^{213} \bmod 467$ | 375 |
| Dekripsi | $375 \cdot (29^{127})^{-1} \bmod 467$ | **100** |

## Penjelasan

**Urutan membacanya:**

1. Penerima memilih rahasia 127 dan mengumumkan 132.
2. Pengirim ingin mengirim angka 100. Ia memilih acak 213.
3. Ia menghitung dua angka, 29 dan 375, lalu mengirim keduanya.
4. Penerima memakai 127 untuk membuang penutup dari 375, hasilnya 100.

Penyadap melihat 467, 2, 132, 29, dan 375. Untuk membuka ia perlu 127 atau 213, yang tidak pernah dikirim.

Pada angka sekecil ini ia masih bisa mencoba semuanya, sehingga pemakaian nyata memakai prima ratusan digit.

Berikutnya: [RSA, DH, dan ElGamal](perbandingan.md).
