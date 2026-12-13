# Tabel Pelangi

!!! tip "Bahasa sederhananya"
    Tabel pelangi **menyimpan sebagian kecil** hitungan, lalu merekonstruksi sisanya saat dibutuhkan.

Menghitung ulang semua hash tiap kali itu boros; menyimpan semuanya butuh memori besar. **Tabel pelangi** (Oechslin, 2003) mengambil jalan tengah.

## Fungsi reduksi

Reduksi mengubah hash **menjadi calon kata sandi lain**. Ini bukan membalik hash.

```mermaid
flowchart LR
    A["0016"] -->|hash| H1["d5153a..."]
    H1 -->|reduksi 0| B["2726"]
    B -->|hash| H2["00f3ca..."]
    H2 -->|reduksi 1| C["6517"]
    C -->|hash| H3["f805ea..."]
    H3 -->|reduksi 2| D["7264"]
```

Dari satu rantai, **hanya awal (`0016`) dan ujung** yang disimpan.

## Mencari

1. Anggap hash sasaran berada di suatu posisi rantai; lanjutkan sampai ujung.
2. Jika ujungnya ada di tabel, jalankan ulang rantai itu dari awal.
3. Nilai tepat sebelum hash sasaran adalah jawabannya.

Reduksi yang **berbeda tiap posisi** (warna pelangi) mengurangi rantai yang menyatu.

## Hasil percobaan

Untuk PIN 4 digit: 600 rantai berisi 50 langkah hanya menghasilkan 253 ujung berbeda, karena banyak rantai menyatu, dan menemukan 167 dari 200 PIN contoh. Tabel ini tidak pernah lengkap, tetapi sangat hemat. **Salt** membuatnya tidak berguna.

## Penjelasan

**Analogi rute angkot:** Anda tidak mencatat semua halte, hanya halte awal dan akhir tiap rute. Untuk mencari satu halte, temukan rutenya dari ujung, lalu telusuri dari awal.

**Reduksi** hanyalah aturan untuk mengubah hash menjadi tebakan berikutnya, misalnya mengambil beberapa digit dan menjadikannya PIN. Ia tidak membalik hash.

Yang ditukar di sini adalah **memori dengan waktu**: simpanan sedikit, hitungan saat mencari lebih banyak.

Berikutnya: [Length Extension](length-extension.md).
