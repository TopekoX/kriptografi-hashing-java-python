# Mengapa Perlu Metode Kasiski?

!!! tip "Bahasa sederhananya"
    Vigenère tidak bisa dipecahkan dengan mencoba semua kunci jika kuncinya panjang. Penyerang perlu akal: **cari dulu panjang kuncinya**, barulah hurufnya.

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

## Penjelasan

**Mengapa panjang kunci begitu penting?** Misalkan panjang kunci 3. Maka huruf ke-1, 4, 7, 10, ... semuanya digeser oleh huruf kunci yang sama. Mereka membentuk satu Caesar cipher biasa.

| Kelompok | Huruf ke | Digeser oleh |
|---|---|---|
| 1 | 1, 4, 7, ... | huruf kunci pertama |
| 2 | 2, 5, 8, ... | huruf kunci kedua |
| 3 | 3, 6, 9, ... | huruf kunci ketiga |

Satu soal sulit berubah menjadi tiga soal mudah. Alih-alih mencoba $26^3 = 17.576$ kunci, cukup memeriksa sekitar $3 \times 26 = 78$ kemungkinan.

Berikutnya: [Menemukan Panjang Kunci](panjang-kunci.md).
