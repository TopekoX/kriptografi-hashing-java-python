# Apa itu Substitusi dan Transposisi?

!!! tip "Bahasa sederhananya"
    Ada dua cara dasar merahasiakan tulisan: **menukar hurufnya**, atau **mengacak urutannya**. Bab ini mengenalkan keduanya.

Bayangkan sebuah kalimat yang tersusun dari kartu huruf. Ada dua cara menyamarkannya:

- **mengganti** tiap kartu dengan kartu lain (**substitusi**), atau
- **mengocok urutan** kartunya (**transposisi**).

Hampir semua cipher, dari zaman kuno sampai [AES](../aes/index.md), dibangun dari dua gerakan ini.

## Jejak sejarah

| Masa | Contoh | Jenis |
|---|---|---|
| Yunani kuno | **Scytale**: pita dililitkan pada tongkat | Transposisi |
| Romawi | [Caesar cipher](../caesar-cipher/index.md) | Substitusi |
| Abad ke-9 | **Al-Kindi** menjelaskan analisis frekuensi | Cara memecahkan substitusi |
| Abad ke-16 | [Vigenère](../vigenere-cipher/index.md) | Substitusi banyak alfabet |
| Perang Dunia I | **ADFGVX** (Jerman) | Gabungan keduanya |

## Jenis substitusi

| Jenis | Cara | Contoh |
|---|---|---|
| Monoalfabet | Satu alfabet pengganti untuk seluruh pesan | Caesar, kata kunci |
| Polialfabet | Alfabet pengganti berubah menurut posisi | Vigenère |
| Blok | Sekelompok bit diganti sekaligus | S-box pada DES dan AES |

## Istilah

| Istilah | Arti |
|---|---|
| Alfabet sandi | Daftar pengganti untuk tiap huruf |
| Permutasi | Susunan ulang urutan |
| Ruang kunci | Banyaknya kemungkinan kunci |

## Penjelasan

**Contoh dengan kata `MAKAN`:**

| Cara | Aturan | Hasil |
|---|---|---|
| Substitusi | Tiap huruf maju satu | `NBLBO` |
| Transposisi | Tulis terbalik | `NAKAM` |

Pada substitusi, huruf M, A, K, N **hilang** diganti huruf lain. Pada transposisi, semua huruf asli **masih ada**, hanya berpindah.

Tabel sejarah menunjukkan bahwa kedua gagasan ini sudah dipakai ribuan tahun. Yang berubah hanyalah kerumitannya.

Berikutnya: [Substitusi Monoalfabet](substitusi.md).
