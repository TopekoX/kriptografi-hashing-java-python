# Membangun Pohon

!!! tip "Bahasa sederhananya"
    Langkah membuat pohonnya, dengan contoh lima data.

1. Hash tiap data menjadi daun.
2. Pasangkan bersebelahan, hash gabungannya.
3. Ulangi sampai tersisa satu.

## Lima data

Hasil program (6 karakter pertama tiap hash):

| Tingkat | Hash |
|---|---|
| 0 (daun) | `4546c3` `2fc0a1` `e8059f` `713486` `f71435` |
| 1 | `ebcd12` `5d58b7` `f71435` |
| 2 | `cfe50b` `f71435` |
| 3 (akar) | `cabdcc` |

Daun kelima tidak punya pasangan, sehingga **naik apa adanya**. Bitcoin memilih cara lain: menggandakan hash terakhir.

## Awalan pembeda

| Simpul | Yang di-hash |
|---|---|
| Daun | `00` diikuti data |
| Dalam | `01` diikuti hash kiri dan kanan |

Tanpa awalan, isi sebuah simpul dalam bisa diaku sebagai data daun (serangan preimage kedua pada pohon). Cara ini dipakai **RFC 6962**.

## Penjelasan

**Membaca tabel tingkat:** tingkat 0 berisi 5 hash data. Tingkat 1 menggabungkan (1,2) dan (3,4), dan yang ke-5 ikut naik. Terus begitu sampai tersisa satu.

**Heksadesimal** seperti `4546c3` hanyalah awal dari hash yang panjang, dipotong agar mudah dibaca.

**Awalan `00` dan `01`** ibarat cap "ini data" dan "ini gabungan", supaya keduanya tidak bisa saling menyamar.

Berikutnya: [Contoh Perhitungan](contoh.md).
