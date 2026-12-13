# Double-and-Add

Operasi utama ECC adalah **perkalian skalar**: $kP = P + P + \dots + P$ sebanyak $k$ kali.

Menjumlahkan satu per satu butuh $k - 1$ operasi. Untuk $k$ berukuran 256 bit, itu mustahil.

## Caranya

Tulis $k$ dalam biner. Mulai dari $P$ (bit pertama), lalu untuk tiap bit berikutnya:

- selalu **gandakan**;
- jika bitnya 1, **tambahkan** $P$.

## Contoh: 26P

$26 = 11010_2$

| Bit | Operasi | Hasil |
|---|---|---|
| 1 | mulai | $P$ |
| 1 | gandakan, tambah | $3P$ |
| 0 | gandakan | $6P$ |
| 1 | gandakan, tambah | $13P$ |
| 0 | gandakan | $26P$ |

Untuk $k$ 256 bit, cukup paling banyak sekitar 512 operasi titik. Jumlahnya sebanding dengan **banyaknya bit**. Ini mirip [eksponensiasi modular](../aritmetika-modular/modulo.md) pada Diffie-Hellman.

!!! warning "Bocoran lewat waktu"
    Versi sederhana ini bekerja lebih lama saat bitnya 1. Penyerang yang mengukur waktu bisa menebak kunci. Pustaka yang baik memakai cara berwaktu tetap.

Berikutnya: [Logaritma Diskret pada Kurva](logaritma.md).
