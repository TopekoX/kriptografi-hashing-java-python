# Bilangan Prima dan Teorema Kecil Fermat

**Bilangan prima** adalah bilangan bulat lebih dari 1 yang hanya habis dibagi 1 dan dirinya sendiri: 2, 3, 5, 7, 11, ... Yang punya faktor lain disebut **komposit**. Angka 1 bukan keduanya.

## Teorema kecil Fermat

Jika $p$ prima dan $a$ tidak habis dibagi $p$:

$$
a^{p-1} \equiv 1 \pmod p
$$

Contoh $p = 5$, $a = 2$: $2^4 = 16$ dan $16 \bmod 5 = 1$.

!!! warning "Hanya berlaku satu arah"
    Jika $a^{n-1} \bmod n \ne 1$, maka $n$ **pasti komposit**. Jika hasilnya 1, $n$ **belum tentu** prima. Contoh: $2^{340} \bmod 341 = 1$, padahal $341 = 11 \times 31$.

Berikutnya: [Uji Keprimaan](uji-prima.md).
