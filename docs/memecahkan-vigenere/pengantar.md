# Mengapa Perlu Metode Kasiski?

Kesulitan memecahkan sebuah cipher sebanding dengan besarnya ruang kunci. Caesar hanya punya 26 kunci. Vigenère punya $26^n$ kunci untuk kunci sepanjang $n$ huruf.

## Brute force dan serangan kamus

| Cara | Ide | Masalah |
|---|---|---|
| Brute force | Coba semua $26^n$ kunci | Terlalu lama untuk kunci panjang |
| Serangan kamus | Coba setiap kata di kamus sebagai kunci | Gagal jika kuncinya bukan kata di kamus |

## Metode Kasiski

Metode ini diterbitkan Friedrich Kasiski pada 1863. Charles Babbage juga menemukannya secara terpisah sebelumnya. Langkahnya tiga:

```mermaid
flowchart LR
    A[1. Cari panjang kunci] --> B[2. Bagi ciphertext menjadi n kelompok] --> C[3. Analisis frekuensi tiap kelompok]
```

Intinya: jika panjang kunci diketahui, satu cipher Vigenère terurai menjadi beberapa **Caesar cipher**, yang sudah bisa kita [pecahkan](../memecahkan-caesar/analisis-frekuensi.md).

Berikutnya: [Menemukan Panjang Kunci](panjang-kunci.md).
