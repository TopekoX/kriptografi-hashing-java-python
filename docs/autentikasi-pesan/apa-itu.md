# Apa itu Autentikasi Pesan?

!!! tip "Bahasa sederhananya"
    Autentikasi pesan menjawab: **apakah pesan ini asli dan tidak diubah?**

Bank menerima pesan terenkripsi "kirim 100 ribu ke Budi". Terenkripsi berarti orang lain tidak bisa **membaca**. Tetapi:

- apakah pesan itu benar dari nasabah?
- apakah isinya tidak diubah di jalan?
- apakah ini pesan kemarin yang dikirim ulang?

[Enkripsi saja tidak menjawabnya](../mode-operasi/manipulasi.md): pada CTR, angka 100 bisa diubah menjadi 999 tanpa kunci.

## Tiga hal yang diperiksa

| Sifat | Pertanyaan | Alat |
|---|---|---|
| Keutuhan | Berubah atau tidak? | MAC |
| Keaslian | Dari siapa? | MAC |
| Kebaruan | Pesan baru atau ulangan? | Nomor urut atau waktu di dalam pesan |

## Analogi segel

MAC seperti **segel khusus** yang hanya bisa dibuat pemegang cap. Penerima yang punya cap yang sama bisa memastikan segelnya asli. Siapa pun tanpa cap tidak bisa membuat segel baru, walaupun sudah melihat ribuan segel.

## Syarat MAC yang aman

Penyerang boleh melihat banyak pasangan pesan dan tag, bahkan memilih pesannya, tetapi tetap **tidak bisa** membuat tag sah untuk pesan yang belum pernah ditandai.

## Keluarga MAC

| MAC | Dibangun dari |
|---|---|
| **HMAC** (RFC 2104) | Fungsi hash |
| CMAC | Cipher blok |
| GMAC, Poly1305 | Aritmetika polinomial, sangat cepat |

## Penjelasan

**Cerita:** Anda menerima pesan "Ini Ibu, transfer 500 ribu". Isinya terbaca jelas, tetapi Anda ingin tahu apakah benar dari Ibu. Keluarga Anda bisa sepakat soal kata rahasia; pesan tanpa bukti kata itu diabaikan.

MAC adalah versi matematisnya: bukti yang **berubah mengikuti isi pesan**, sehingga tidak bisa dipindahkan ke pesan lain.

**Tag** adalah deretan pendek (misalnya 32 byte) yang ditempelkan pada pesan. Penerima menghitung ulang tag dengan kunci yang sama, lalu membandingkannya.

Berikutnya: [MAC](mac.md).
