# Double-and-Add

!!! tip "Bahasa sederhananya"
    Cara cepat menjumlahkan sebuah titik ribuan kali: **gandakan** berulang, dan tambah sesekali.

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

## Penjelasan

**Analogi:** untuk mencapai 26, lebih cepat menggandakan (1, 3, 6, 13, 26) daripada menambah 1 sebanyak 26 kali.

**Cara mengubah 26 ke biner:** $26 = 16 + 8 + 2$, sehingga ditulis `11010`.

**Membaca tabel:** bit pertama adalah titik awal. Tiap bit berikutnya selalu digandakan; bila bitnya 1, ditambah $P$ sekali. Lima bit cukup dengan 6 operasi, bukan 25.

Untuk kunci 256 bit, penghematannya dari angka yang mustahil menjadi beberapa ratus operasi.

Berikutnya: [Logaritma Diskret pada Kurva](logaritma.md).
