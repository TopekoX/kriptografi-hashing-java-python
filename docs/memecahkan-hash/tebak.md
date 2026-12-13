# Brute Force dan Kamus

!!! tip "Bahasa sederhananya"
    Dua cara menebak: **semua** kemungkinan, atau yang **paling mungkin** lebih dulu.

## Brute force

Coba semua kemungkinan berurutan: `aaaa`, `aaab`, ... Pasti berhasil, tetapi waktunya naik eksponensial terhadap panjang.

## Serangan kamus

Coba dulu yang **sering dipakai**, beserta variasinya:

| Dasar | Variasi |
|---|---|
| `rahasia` | `Rahasia`, `rahasia123` |
| `password` | `P@ssw0rd` |

Jauh lebih cepat daripada brute force, karena mengikuti kebiasaan manusia.

## Peran salt

**Salt** adalah nilai acak yang berbeda untuk tiap pengguna dan disimpan di samping hash.

| Tanpa salt | Dengan salt |
|---|---|
| Sandi sama, hash sama | Hash berbeda |
| Satu tebakan menguji semua akun | Harus menebak per akun |
| Tabel siap pakai berguna | Tabel tidak berguna |

Salt **tidak** rahasia. Jika bocor, satu akun tetap bisa ditebak; karena itu hash-nya juga harus [dibuat lambat](../turunan-kunci/index.md).

## Penjelasan

**Contoh:** pengguna memakai `Rahasia123`. Brute force 10 karakter nyaris tidak selesai. Serangan kamus menemukannya dalam beberapa tebakan, karena polanya lazim: kata umum, huruf awal besar, angka di belakang.

**Salt dengan contoh:**

| Pengguna | Sandi | Salt | Yang di-hash |
|---|---|---|---|
| Ani | rahasia | `x7Qp` | `x7Qprahasia` |
| Budi | rahasia | `m2Lk` | `m2Lkrahasia` |

Hash keduanya sama sekali berbeda, padahal sandinya sama.

Berikutnya: [Tabel Pelangi](pelangi.md).
