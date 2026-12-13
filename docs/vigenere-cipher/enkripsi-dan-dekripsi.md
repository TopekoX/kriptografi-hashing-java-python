# Enkripsi dan Dekripsi

!!! tip "Bahasa sederhananya"
    Vigenère adalah Caesar yang **geserannya berganti-ganti**. Kuncinya sebuah kata; tiap huruf kata itu menentukan geseran untuk satu huruf pesan.

Misalkan $x_i$ huruf ke-$i$ pada pesan, dan $k_i$ huruf kunci yang berpasangan dengannya.

## Enkripsi

$$
E(x_i) = (x_i + k_i) \bmod 26
$$

## Dekripsi

$$
D(x_i) = (x_i - k_i) \bmod 26
$$

Bedanya dengan Caesar hanya satu: $k$ kini **berubah** dari huruf ke huruf.

## Jika kunci lebih pendek dari pesan

Kunci **diulang dari awal**:

```text
Pesan : BELAJARKRIPTO
Kunci : KUNCIKUNCIKUN
```

Modulo 26 menjaga hasil tetap di rentang 0–25, termasuk saat pengurangan menghasilkan bilangan negatif.

## Penjelasan

**Langkah demi langkah** untuk pesan `BE` dengan kunci `KU`:

| Pesan | Nomor | Kunci | Nomor | Jumlah mod 26 | Hasil |
|---|---:|---|---:|---:|---|
| B | 1 | K | 10 | 11 | L |
| E | 4 | U | 20 | 24 | Y |

Lambang $x_i$ dibaca "huruf ke-$i$ dari pesan", dan $k_i$ "huruf kunci yang jatuh di posisi itu". Jika kuncinya hanya lima huruf, huruf keenam memakai huruf kunci pertama lagi.

**Mengapa lebih sulit ditebak?** Dua huruf `E` pada pesan bisa berubah menjadi huruf yang berbeda, tergantung huruf kunci yang kebetulan berada di atasnya.

Berikutnya: [Contoh Perhitungan](contoh.md).
