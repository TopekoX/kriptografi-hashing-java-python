# Contoh Perhitungan

OTP juga bisa memakai huruf, seperti Caesar, tetapi **setiap huruf punya pergeseran acak sendiri**.

$$
E(x_i) = (x_i + k_i) \bmod 26 \qquad D(y_i) = (y_i - k_i) \bmod 26
$$

Pesan `KOPI`, alfabet A–Z (0–25), dan kunci acak `7, 19, 3, 22`.

## Enkripsi

| Huruf | $x_i$ | $k_i$ | $(x_i + k_i) \bmod 26$ | Hasil |
|---|---:|---:|---:|---|
| K | 10 | 7 | 17 | R |
| O | 14 | 19 | 7 | H |
| P | 15 | 3 | 18 | S |
| I | 8 | 22 | 4 | E |

## Dekripsi

| Huruf | $y_i$ | $k_i$ | $(y_i - k_i) \bmod 26$ | Hasil |
|---|---:|---:|---:|---|
| R | 17 | 7 | 10 | K |
| H | 7 | 19 | 14 | O |
| S | 18 | 3 | 15 | P |
| E | 4 | 22 | 8 | I |

## Mengapa brute force tidak berguna?

Ciphertext `RHSE` bisa "dibuka" menjadi **kata empat huruf apa pun** dengan memilih kunci yang sesuai. Kunci `17, 0, 18, 4` menghasilkan `AHAA`; kunci lain menghasilkan `TEHH`, `ROTI`, atau `NASI`. Penyerang yang mencoba semua kunci akan menemukan semuanya, tanpa cara untuk tahu mana yang asli.

Berikutnya: [Kuis](kuis.md).
