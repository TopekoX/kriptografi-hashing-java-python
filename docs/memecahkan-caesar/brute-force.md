# Serangan Brute Force

!!! tip "Bahasa sederhananya"
    **Brute force** artinya mencoba semua kemungkinan sampai berhasil. Seperti membuka gembok angka dengan mencoba 000, 001, 002, dan seterusnya.

    Cara ini selalu berhasil. Pertanyaannya hanya: **berapa lama?**

## Masalahnya: ruang kunci terlalu kecil

**Ruang kunci** (*key space*) adalah himpunan semua kunci yang mungkin. Pada Caesar cipher ukurannya hanya sebesar alfabet:

| Alfabet | Banyak kunci |
|---|---:|
| A–Z | 26 |
| A–Z dan spasi | 27 |
| Byte (seperti ASCII diperluas) | 256 |

Sebanyak 256 kunci pun masih sangat sedikit bagi komputer.

## Apakah enkripsi berulang membantu?

Tidak. Mengenkripsi dengan kunci 2 lalu kunci 3 sama persis dengan sekali enkripsi memakai kunci 5:

$$
E_3(E_2(x)) = (x + 2 + 3) \bmod 26 = E_5(x)
$$

Penyerang tetap hanya perlu mencoba kunci sebanyak ukuran alfabet.

## Cara kerja brute force

1. Coba kunci 0, 1, 2, dan seterusnya sampai ukuran alfabet dikurangi 1.
2. Dekripsi ciphertext dengan setiap kunci.
3. Cari hasil yang **bermakna**.

```mermaid
flowchart LR
    A[Ciphertext] --> B[Coba kunci k] --> C{Terbaca?}
    C -->|tidak| D[k + 1] --> B
    C -->|ya| E[Kunci ditemukan]
```

Langkah ketiga mudah bagi manusia. Agar komputer bisa melakukannya sendiri, ia perlu cara **mengenali bahasa**, misalnya dengan mencocokkan kata-kata terhadap kamus.

Karena kelemahan ini, sistem modern tidak memakai Caesar cipher. AES-128, misalnya, memiliki $2^{128}$ kemungkinan kunci.

## Penjelasan

Pada Caesar cipher, jawabannya "sebentar sekali", karena kuncinya cuma 26. Contoh penyerang yang menangkap `LEX`:

| Kunci dicoba | Hasil |
|---:|---|
| 1 | KDW |
| 2 | JCV |
| 3 | **IBU** ← terbaca |

Penyerang tidak perlu tahu kunci aslinya. Ia cukup mencari hasil yang membentuk kata.

**Intinya:** sebuah cipher hanya aman jika jumlah kuncinya begitu banyak sehingga mustahil dicoba semua. Itu syarat **pertama**, belum tentu cukup, seperti akan terlihat pada analisis frekuensi.

Berikutnya: [Kuis Brute Force](kuis-brute-force.md).
