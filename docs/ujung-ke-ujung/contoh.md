# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    Kita jalankan seluruh alur dengan angka kecil: sepakati rahasia, putar roda gigi, lalu kunci satu huruf.

## 1. Menyepakati rahasia

Dengan $p = 23$ dan $g = 5$, seperti pada [contoh Diffie-Hellman](../diffie-hellman/contoh.md):

| | Ani | Budi |
|---|---|---|
| Rahasia | 6 | 15 |
| Dikirim | $5^6 \bmod 23 = 8$ | $5^{15} \bmod 23 = 19$ |
| Hasil | $19^6 \bmod 23 = 2$ | $8^{15} \bmod 23 = 2$ |

Rahasia bersama: **2**.

## 2. Memutar roda gigi

Sebagai pengganti HMAC:

- kunci pesan $= (3r + 1) \bmod 100$
- rantai berikut $= (7r + 5) \bmod 100$

Mulai dari $r = 2$:

| Pesan | Rantai dipakai | Kunci pesan | Rantai berikutnya |
|---|---|---|---|
| 1 | 2 | 7 | 19 |
| 2 | 19 | 58 | 38 |
| 3 | 38 | 15 | 71 |

## 3. Mengunci satu huruf

Ani mengirim `H` (72) sebagai pesan pertama, dengan kunci 7:

$$
72 \oplus 7 = 79
$$

Budi memutar roda giginya sendiri, mendapat kunci 7, lalu $79 \oplus 7 = 72$, yaitu `H`.

## 4. Huruf yang sama, hasil berbeda

Jika `H` dikirim lagi sebagai pesan kedua: $72 \oplus 58 = 114$. Server tidak bisa tahu bahwa isinya sama.

## Coba sendiri

Berapa kunci pesan keempat? Rantainya 71, sehingga $(3 \times 71 + 1) \bmod 100 = 14$.

Berikutnya: [Batas Perlindungan](batas.md).
