# scrypt dan Argon2

!!! tip "Bahasa sederhananya"
    Selain lambat, KDF modern juga **rakus memori**, supaya penyerang tidak bisa menebak ribuan sekaligus.

Gagasannya: paksa tiap tebakan memakai **banyak memori**. Memori mahal digandakan pada GPU dan perangkat khusus.

| Fungsi | Tahun | Parameter | Catatan |
|---|---|---|---|
| bcrypt | 1999 | Biaya | Masih layak; memori kecil, sandi dibatasi 72 byte |
| **scrypt** | 2009 (RFC 7914) | N, r, p | Butuh memori besar |
| **Argon2id** | 2015 (RFC 9106) | Memori, iterasi, paralel | Pemenang *Password Hashing Competition*; pilihan utama |

## Memori scrypt

$$
\text{memori} \approx 128 \times r \times N \text{ byte}
$$

Untuk $N = 2^{14}$ dan $r = 8$: $128 \times 8 \times 16384 = 16$ MiB **per tebakan**. Seribu tebakan paralel membutuhkan 16 GiB.

## Ketersediaan

| Bahasa | PBKDF2 | scrypt | Argon2 |
|---|---|---|---|
| Python (pustaka standar) | Ya | Ya | Tidak (pakai `argon2-cffi`) |
| Java (JDK) | Ya | Tidak (pakai Bouncy Castle) | Tidak (pakai Bouncy Castle) |

## Penjelasan

**Analogi:** ujian yang membutuhkan satu meja besar per orang. Menyewa 1.000 penjoki berarti harus menyediakan 1.000 meja besar. Prosesornya boleh murah, mejanya yang mahal.

**MiB** adalah satuan memori, kira-kira satu juta byte. 16 MiB kecil untuk satu kali masuk di server, tetapi besar jika dikalikan ribuan tebakan paralel.

Jika pustakanya tersedia, pilih **Argon2id**.

Berikutnya: [Menyimpan dan Memilih](memilih.md).
