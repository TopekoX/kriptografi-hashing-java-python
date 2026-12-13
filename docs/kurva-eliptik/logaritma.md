# Logaritma Diskret pada Kurva

| Arah | Diketahui | Dicari | Kesulitan |
|---|---|---|---|
| Maju | $k$ dan $P$ | $Q = kP$ | Mudah (double-and-add) |
| Balik | $P$ dan $Q$ | $k$ | Sangat sulit |

Arah balik disebut **masalah logaritma diskret kurva eliptik** (ECDLP). Inilah fungsi satu arah pada ECC.

Pada kurva yang baik, cara umum terbaik butuh sekitar $\sqrt{n}$ langkah. Untuk $n$ 256 bit, itu sekitar $2^{128}$.

Akibatnya, pasangan kunci ECC adalah:

- **kunci privat**: bilangan acak $d$ antara 1 dan $n-1$;
- **kunci publik**: titik $Q = dG$.

Berikutnya: [ECDH](ecdh.md).
