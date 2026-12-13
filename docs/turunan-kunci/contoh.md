# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    PBKDF2 dikerjakan dengan angka kecil, lalu kita hitung berapa lama penyerang bekerja.

PBKDF2 mini: "HMAC" diganti $f(k, x) = (7k + x) \bmod 100$ agar bisa dihitung tangan.

Kata sandi $k = 5$, salt $= 12$, tiga putaran.

| Putaran | Hitungan | U |
|---|---|---|
| 1 | (7 × 5 + 12) mod 100 | 47 |
| 2 | (7 × 5 + 47) mod 100 | 82 |
| 3 | (7 × 5 + 82) mod 100 | 17 |

Kunci adalah XOR semuanya:

| Nilai | Biner |
|---|---|
| 47 | `0101111` |
| 82 | `1010010` |
| 17 | `0010001` |
| XOR | `1101100` = **108** |

## Menghitung biaya serangan

Misalkan penyerang mampu $10^{10}$ HMAC per detik, dan kata sandi terdiri atas 8 huruf kecil ($2{,}1 \times 10^{11}$ kemungkinan).

| Cara simpan | Tebakan per detik | Mencoba semua |
|---|---|---|
| Satu hash | $10^{10}$ | sekitar 21 detik |
| PBKDF2 600.000 putaran | sekitar 16.700 | sekitar 145 hari |

Angka kecepatan hanya ilustrasi. Yang penting perbandingannya: biaya naik sebanyak jumlah putaran. Kata sandi yang lebih panjang menaikkannya jauh lebih besar lagi.

## Penjelasan

**Membaca tabel putaran:** tiap baris memakai hasil $U$ baris sebelumnya. Itulah "rantai" yang harus dilalui.

**XOR tiga angka** dikerjakan per kolom: jika jumlah angka 1 pada kolom itu ganjil hasilnya 1, jika genap 0.

**Hitungan serangan:** $2{,}1 \times 10^{11}$ berarti sekitar 210 miliar kemungkinan. Dibagi 10 miliar tebakan per detik hanya 21 detik. Dengan PBKDF2, tiap tebakan menjadi 600.000 kali lebih berat.

Berikutnya: [scrypt dan Argon2](memori.md).
