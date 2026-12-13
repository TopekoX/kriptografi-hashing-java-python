# Logaritma Diskret

## Pangkat modular: mudah

Diberikan $b$, $c$, dan $m$, hitung:

$$
a = b^c \bmod m
$$

Caranya **kuadratkan-dan-kalikan**: cukup sekitar $\log_2 c$ langkah. Contoh $3^{13} \bmod 7$, dengan $13 = 1101_2$:

| Bit (dari kanan) | Kuadrat ke-$i$ dari 3 (mod 7) | Hasil |
|---:|---:|---:|
| 1 | 3 | 3 |
| 0 | 2 | 3 |
| 1 | 4 | 5 |
| 1 | 2 | 3 |

Jadi $3^{13} \bmod 7 = 3$.

## Logaritma diskret: sulit

Diberikan $a$, $b$, dan $m$, cari $c$. Hasil pangkat modular melompat-lompat tanpa pola yang mudah dipakai.

| Cara | Langkah |
|---|---|
| Coba satu per satu | sekitar $m$ |
| Baby-step giant-step | sekitar $\sqrt m$, dengan memori $\sqrt m$ |

Untuk modulus 2048 bit, keduanya mustahil. **Diffie-Hellman** dan **ElGamal** bergantung pada kesulitan ini.

!!! note "Akar primitif"
    Jika pangkat-pangkat $b$ menghasilkan **semua** angka dari $1$ sampai $p-1$, $b$ disebut akar primitif dari $p$. Jika tidak, beberapa nilai $c$ bisa memberi $a$ yang sama.

Berikutnya: [Mengapa Bilangan Prima?](mengapa-prima.md).
