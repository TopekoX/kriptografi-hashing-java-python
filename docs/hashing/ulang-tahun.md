# Paradoks Ulang Tahun

Berapa orang yang diperlukan agar peluang ada dua orang berulang tahun sama melebihi 50%? Jawabannya hanya **23**.

## Menghitungnya

Peluang **tidak ada** yang sama pada $n$ orang:

$$
\frac{365}{365} \times \frac{364}{365} \times \dots \times \frac{365 - n + 1}{365}
$$

Peluang **ada** yang sama adalah 1 dikurangi nilai tersebut.

![Grafik peluang ulang tahun sama](../assets/images/ulang-tahun.svg)

| Jumlah orang | Peluang |
|---|---|
| 10 | 11,7% |
| 23 | 50,7% |
| 40 | 89,1% |
| 57 | 99,0% |

Terasa janggal karena yang dihitung bukan "ada yang sama dengan **saya**", melainkan **semua pasangan**. Pada 23 orang ada 253 pasangan.

## Kaitannya dengan hash

Untuk $N$ kemungkinan, tabrakan diperkirakan muncul setelah sekitar $\sqrt{N}$ percobaan. Untuk digest $d$ bit, $N = 2^d$, sehingga:

$$
\sqrt{2^d} = 2^{d/2}
$$

Ini disebut **serangan ulang tahun**. Akibatnya, hash 128 bit hanya memberi keamanan tabrakan paling banyak 64 bit, dan SHA-256 memberi 128 bit.

Berikutnya: [MD5, SHA-1, SHA-2, SHA-3](algoritma.md).
