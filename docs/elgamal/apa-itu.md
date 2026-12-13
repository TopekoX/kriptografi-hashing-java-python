# Apa itu ElGamal?

!!! tip "Bahasa sederhananya"
    ElGamal memungkinkan orang mengirim pesan rahasia kepada Anda **kapan saja**, cukup dengan kunci publik yang sudah Anda umumkan.

[Diffie-Hellman](../diffie-hellman/index.md) membuat dua pihak memiliki rahasia bersama, tetapi keduanya harus **aktif** bertukar pesan. Bagaimana jika penerima sedang tidak terhubung?

**Taher ElGamal** (1985) menjawabnya: penerima mengumumkan separuh pertukaran itu untuk selamanya sebagai **kunci publik**. Pengirim membuat separuh lainnya kapan saja, langsung membentuk rahasia, dan menutupi pesan.

## Analogi

1. Penerima memajang gembok yang tipenya diketahui semua orang (kunci publik).
2. Pengirim membuat gembok sekali pakai (nilai $k$), lalu mengunci pesan.
3. Bersama pesan, ia menyertakan "petunjuk" $c_1$ yang hanya berguna bagi pemilik kunci privat.

## Komponen

| Lambang | Nama | Sifat |
|---|---|---|
| $p$ | Prima besar | Publik |
| $g$ | Pembangkit | Publik |
| $x$ | Kunci privat | Rahasia |
| $h = g^x \bmod p$ | Kunci publik | Publik |
| $k$ | Acak sekali pakai | Rahasia, lalu dibuang |

## Turunannya

| Turunan | Kegunaan |
|---|---|
| DSA | Tanda tangan digital |
| ECIES | Enkripsi dengan kurva eliptik |
| ElGamal eksponensial | Penghitungan suara elektronik |

## Penjelasan

**Masalah yang diselesaikan.** Pada Diffie-Hellman, kedua pihak harus saling membalas. ElGamal memisahkan waktunya: penerima menyiapkan bagiannya sekali, pengirim melengkapinya belakangan.

**Cerita singkat:** Bob menaruh $h$ di profilnya hari Senin. Hari Jumat, saat Bob tidak daring, Alice mengambil $h$, mengunci pesan, dan mengirimnya. Bob membukanya kapan pun dengan $x$.

**Membaca tabel komponen:** yang berstatus "publik" boleh dilihat penyerang tanpa membahayakan. Hanya $x$ dan $k$ yang harus dijaga.

Berikutnya: [Algoritma](algoritma.md).
