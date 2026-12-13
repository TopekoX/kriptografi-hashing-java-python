# Masalah Kriptografi Simetris

[AES](../aes/index.md) sangat kuat, tetapi ada tiga hal yang tidak bisa diselesaikannya sendiri.

## 1. Pertukaran kunci

Alice dan Bob harus memiliki kunci yang sama **sebelum** bisa berkomunikasi dengan aman. Jika kunci dikirim lewat jaringan yang disadap, penyadapnya ikut memilikinya.

## 2. Jumlah kunci

Jika $n$ orang ingin saling berkirim pesan secara pribadi, setiap **pasangan** butuh kunci sendiri:

$$
\frac{n(n-1)}{2}
$$

Dengan pasangan kunci publik dan privat, cukup $2n$ kunci.

| Orang | Simetris | Asimetris |
|---:|---:|---:|
| 10 | 45 | 20 |
| 1.000 | 499.500 | 2.000 |
| 1.000.000 | sekitar 500 miliar | 2.000.000 |

Kunci simetris tumbuh secara **kuadratik**, kunci asimetris secara **linear**.

## 3. Bukti pengirim

Karena Alice dan Bob memegang kunci yang sama, Bob tidak bisa membuktikan kepada orang lain bahwa sebuah pesan dibuat Alice; Bob sendiri pun bisa membuatnya. Kriptografi asimetris menyediakan **tanda tangan digital** untuk ini.

Berikutnya: [Kunci Publik dan Privat](kunci-publik.md).
