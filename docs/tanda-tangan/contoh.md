# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    Menandatangani dan memeriksa kata `HALO` dengan angka kecil.

Memakai kunci RSA kecil: $n = 2773$, $e = 17$, $d = 157$, dan **hash mainan** berupa jumlah nomor huruf.

## Menandatangani "HALO"

| Langkah | Hitungan | Hasil |
|---|---|---|
| Hash | 8 + 1 + 12 + 15 | 36 |
| Tanda tangan | $36^{157} \bmod 2773$ | **2070** |

## Memverifikasi

| Langkah | Hitungan | Hasil |
|---|---|---|
| Buka tanda tangan | $2070^{17} \bmod 2773$ | 36 |
| Hash pesan yang diterima | `HALO` | 36 |
| Bandingkan | 36 = 36 | **Sah** |

## Apa yang salah dengan hash ini?

`LAHO` juga menghasilkan 36, sehingga tanda tangan 2070 **sah untuk pesan yang berbeda**. Inilah mengapa hash harus [tahan tabrakan](../hashing/index.md): kekuatan tanda tangan tidak melebihi kekuatan hash-nya.

## Penjelasan

**Alurnya:** kata diubah dulu menjadi angka ringkas (hash), yaitu 36. Angka itu "ditandatangani" dengan kunci privat menjadi 2070. Pemeriksa membuka 2070 dengan kunci publik, mendapat 36, lalu membandingkannya dengan hash pesan yang ia terima.

**Coba pesan diubah** menjadi `HALI`: hashnya $8 + 1 + 12 + 9 = 30$. Tanda tangan tetap membuka 36, dan $36 \ne 30$, sehingga ditolak.

**Hash mainan** ini sengaja buruk agar terlihat bahayanya. Program nyata memakai SHA-256.

Berikutnya: [Tanda Tangan RSA](rsa.md).
