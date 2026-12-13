# Dekripsi

Dekripsi DES memakai **algoritma yang sama**. Bedanya hanya urutan subkunci:

| | Ronde 1 | Ronde 2 | ... | Ronde 16 |
|---|---|---|---|---|
| Enkripsi | $K_1$ | $K_2$ | ... | $K_{16}$ |
| Dekripsi | $K_{16}$ | $K_{15}$ | ... | $K_1$ |

## Mengapa bisa?

XOR dengan nilai yang sama dua kali menghilangkannya. Karena $L_i = R_{i-1}$:

$$
R_i \oplus f(L_i, K_i) = L_{i-1} \oplus f(R_{i-1}, K_i) \oplus f(R_{i-1}, K_i) = L_{i-1}
$$

Ronde bisa "diputar mundur" tanpa pernah membalik fungsi $f$. Pertukaran paruh di akhir membuat urutan masuknya pas untuk dekripsi.

Berikutnya: [Mode Operasi dan Padding](mode-padding.md).
