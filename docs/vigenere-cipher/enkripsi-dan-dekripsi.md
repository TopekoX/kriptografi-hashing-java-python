# Enkripsi dan Dekripsi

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

Berikutnya: [Contoh Perhitungan](contoh.md).
