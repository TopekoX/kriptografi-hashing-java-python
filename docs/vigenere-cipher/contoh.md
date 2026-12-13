# Contoh Perhitungan

Pesan `SAYA SUKA KOPI`, kunci `KUNCI`, alfabet 26 huruf. Spasi tidak ada di alfabet, sehingga dilewati tanpa memakai huruf kunci.

![Penyelarasan kunci dengan pesan](../assets/images/vigenere-kunci.svg)

## Enkripsi

| Pesan | $x_i$ | Kunci | $k_i$ | $(x_i + k_i) \bmod 26$ | Hasil |
|---|---:|---|---:|---:|---|
| S | 18 | K | 10 | 2 | C |
| A | 0 | U | 20 | 20 | U |
| Y | 24 | N | 13 | 11 | L |
| A | 0 | C | 2 | 2 | C |
| S | 18 | I | 8 | 0 | A |
| U | 20 | K | 10 | 4 | E |

Lanjutkan sampai selesai:

```text
Plaintext : SAYA SUKA KOPI
Ciphertext: CULC AEEN MWZC
```

Perhatikan:

- huruf **A** pada pesan bisa menjadi U, C, atau N;
- huruf **C** pada ciphertext berasal dari S, A, dan I.

Inilah yang membuat [analisis frekuensi](../memecahkan-caesar/analisis-frekuensi.md) biasa tidak langsung berhasil.

## Dekripsi

Kunci yang **sama** dikurangkan. Contoh huruf L dengan kunci N:

$$
(11 - 13) \bmod 26 = -2 \bmod 26 = 24 \quad (\text{Y})
$$

Berikutnya: [Kuis](kuis.md).
