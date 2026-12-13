# AddRoundKey dan Ekspansi Kunci

## AddRoundKey

State di-[XOR](../one-time-pad/xor.md) dengan kunci ronde 16 byte. Hanya langkah inilah yang melibatkan kunci.

## Ekspansi kunci (AES-128)

Kunci 4 word ($w_0$–$w_3$) diperluas menjadi 44 word ($w_0$–$w_{43}$), yaitu 11 kunci ronde.

Untuk setiap word baru $w_i$:

- biasanya $w_i = w_{i-4} \oplus w_{i-1}$,
- jika $i$ kelipatan 4, $w_{i-1}$ lebih dulu **diputar** satu byte, dilewatkan ke **S-box**, lalu di-XOR dengan **konstanta ronde**.

Konstanta ronde (byte pertama): `01 02 04 08 10 20 40 80 1B 36`.

## Contoh: menghitung $w_4$

Kunci `2B7E1516 28AED2A6 ABF71588 09CF4F3C`:

| Langkah | Nilai |
|---|---|
| $w_3$ | `09CF4F3C` |
| Diputar | `CF4F3C09` |
| S-box | `8A84EB01` |
| XOR konstanta `01000000` | `8B84EB01` |
| XOR $w_0$ = `2B7E1516` | `A0FAFE17` |

AES-256 memakai pola serupa dengan jarak 8 word, ditambah satu langkah S-box di tengahnya.

Berikutnya: [Dekripsi](dekripsi.md).
