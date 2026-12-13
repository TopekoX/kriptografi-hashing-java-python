# Contoh Pemeriksaan Rantai

!!! tip "Bahasa sederhananya"
    Kita berperan sebagai browser dan memeriksa tiga sertifikat satu per satu.

Browser membuka `toko.contoh` pada tahun 2026 dan menerima:

| Sertifikat | Subjek | Penerbit | Berlaku sampai | CA? |
|---|---|---|---|---|
| S1 | `toko.contoh` | Menengah | 2027 | Tidak |
| S2 | Menengah | Akar | 2032 | Ya |
| S3 | Akar | Akar | 2040 | Ya |

## Langkah demi langkah

| No | Pemeriksaan | Hasil |
|---|---|---|
| 1 | Nama S1 = alamat yang dibuka | ✔ |
| 2 | S1, S2, S3 belum kedaluwarsa pada 2026 | ✔ |
| 3 | Tanda tangan S1 cocok dengan kunci publik S2 | ✔ |
| 4 | Tanda tangan S2 cocok dengan kunci publik S3 | ✔ |
| 5 | S2 dan S3 boleh menerbitkan (CA) | ✔ |
| 6 | Kunci S3 ada di daftar kepercayaan | ✔ |

Hasil: **diterima**.

## Jika sesuatu berubah

| Kejadian | Gagal di |
|---|---|
| Dibuka tahun 2028 | 2 |
| Penyerang mengganti kunci publik di S1 | 3 |
| Pemilik `toko.contoh` menerbitkan sertifikat `bank.contoh` | 5 |
| Penyerang membuat akar sendiri | 6 |

Semua skenario ini dijalankan di bagian implementasi.

## Penjelasan

**Tiga sertifikat itu:**

- **S1** milik toko, dikeluarkan oleh Menengah.
- **S2** milik Menengah, dikeluarkan oleh Akar.
- **S3** milik Akar, ditandatangani sendiri.

Kolom **Penerbit** satu baris harus sama dengan **Subjek** baris di bawahnya. Itulah sambungan rantainya.

**Aturan sederhananya:** semua pemeriksaan harus lolos. Satu tanda silang saja sudah cukup untuk menolak. Tabel kedua menunjukkan pemeriksaan mana yang menangkap tiap jenis kecurangan.

Berikutnya: [Praktik OpenSSL](praktik.md).
