# Konstruksi Merkle-Damgård

!!! tip "Bahasa sederhananya"
    Pesan panjang diolah **potong demi potong**, dan hasil tiap potongan menjadi bekal potongan berikutnya.

SHA-256, seperti MD5 dan SHA-1, memakai pola yang sama: fungsi kompresi berukuran tetap dipakai berantai.

```mermaid
flowchart LR
    IV["nilai awal"] --> F1["f"]
    M1["blok 1"] --> F1
    F1 --> F2["f"]
    M2["blok 2"] --> F2
    F2 --> F3["f"]
    M3["blok 3 + padding"] --> F3
    F3 --> H["hash"]
```

## Mengapa pola ini?

Merkle dan Damgård (1989) membuktikan: jika fungsi kompresinya tahan tabrakan, dan panjang pesan ikut dimasukkan pada padding, maka seluruh hash tahan tabrakan. Perancang cukup memikirkan satu fungsi kecil.

## Versi mainan

Keadaan berupa bilangan 0 sampai 99, dengan $f(h, m) = (7h + m) \bmod 100$ dan nilai awal 1. Pesan: blok 42, 17, 30, lalu blok panjang 03.

| Blok | Hitungan | Keadaan |
|---|---|---|
| 42 | (7 × 1 + 42) mod 100 | 49 |
| 17 | (7 × 49 + 17) mod 100 | 60 |
| 30 | (7 × 60 + 30) mod 100 | 50 |
| 03 | (7 × 50 + 3) mod 100 | **53** |

## Celahnya

Hash **53** adalah keadaan terakhir. Siapa pun bisa melanjutkan: menambah blok 99 menghasilkan $(7 \times 53 + 99) \bmod 100 = 70$, tanpa mengetahui blok sebelumnya. Inilah [length extension](../memecahkan-hash/length-extension.md).

## Penjelasan

**Analogi estafet:** tiap pelari (fungsi $f$) menerima tongkat dari pelari sebelumnya, menambahkan satu blok pesan, lalu meneruskannya. Tongkat terakhir adalah hash.

**Membaca versi mainan:** $f(h, m)$ berarti "ambil keadaan $h$, kalikan 7, tambah blok $m$, ambil dua digit terakhir".

**Celahnya** ada karena tongkat terakhir diumumkan. Siapa pun bisa mengambil tongkat itu dan melanjutkan lari.

Berikutnya: [Padding dan Jadwal Pesan](padding.md).
