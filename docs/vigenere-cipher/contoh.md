# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    Kita kerjakan Vigenère dengan tangan: tulis kunci berulang di bawah pesan, lalu jumlahkan nomor hurufnya berpasangan.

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

## Penjelasan

**Urutan mengerjakannya:**

1. Tulis pesan tanpa spasi.
2. Di bawahnya, tulis kunci `KUNCI` berulang sampai sepanjang pesan.
3. Ubah tiap pasangan menjadi angka (A = 0).
4. Jumlahkan; jika hasilnya 26 atau lebih, kurangi 26.
5. Ubah angka kembali menjadi huruf.

Contoh baris `Y` dengan `N`: $24 + 13 = 37$, lalu $37 - 26 = 11$, yaitu `L`.

**Kesalahan yang sering terjadi:** spasi ikut "memakan" satu huruf kunci. Pada aturan halaman ini spasi dilewati. Pengirim dan penerima harus memakai aturan yang sama, atau hasilnya kacau mulai dari spasi pertama.

Berikutnya: [Kuis](kuis.md).
