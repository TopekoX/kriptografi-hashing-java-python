# Deteksi Bahasa

Pada [serangan brute force](../memecahkan-caesar/brute-force.md), kita masih memeriksa semua hasil dekripsi dengan mata sendiri. Bab ini mengajarkan komputer **mengenali sendiri** hasil yang benar, yaitu teks yang berbahasa Indonesia.

## Isi bab

1. [Mengapa Perlu Deteksi Bahasa?](pengantar.md)

**Python**

1. [Memuat Kamus dan Menghitung Kata](python-kamus.md)
2. [Klasifikasi Teks](python-klasifikasi.md)
3. [Pemecah Otomatis](python-pecahkan.md)

**Java**

1. [Membaca Kamus](java-kamus.md)
2. [Detektor Bahasa](java-detektor.md)
3. [Pemecah Otomatis](java-pecahkan.md)

**Lanjutan**

1. [Pendekatan Machine Learning](machine-learning.md)

## Susunan file

```text
examples/
  data/kata_indonesia.txt   kamus kecil, satu kata per baris
  python/                   kode Python
  java/                     kode Java
```

Kode membaca kamus dari folder `data`, jadi pertahankan susunan ini.
