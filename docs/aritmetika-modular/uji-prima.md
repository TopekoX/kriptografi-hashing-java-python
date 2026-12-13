# Uji Keprimaan

## Cara naif: coba bagi

Cukup coba pembagi sampai $\sqrt n$. Jika $n = a \times b$, keduanya tidak mungkin sama-sama lebih besar daripada $\sqrt n$.

### Mengapa dianggap lambat?

Ukuran masukan sebuah bilangan adalah **banyak bitnya**, $k$. Karena $n \approx 2^k$:

$$
\sqrt n \approx 2^{k/2}
$$

Waktunya tumbuh **eksponensial** terhadap panjang bilangan. Prima pada RSA panjangnya sekitar 1024 bit.

## Uji Fermat

Pilih beberapa basis $a$ acak, lalu periksa $a^{n-1} \bmod n = 1$. Satu basis saja yang gagal membuktikan $n$ komposit; basis itu disebut **saksi**.

Masalahnya **bilangan Carmichael**, misalnya $561 = 3 \times 11 \times 17$. Ia komposit, tetapi lolos untuk **semua** basis yang tidak punya faktor sama dengannya.

## Uji Miller-Rabin

Tulis $n - 1 = 2^s \cdot d$ dengan $d$ ganjil. Basis $a$ lolos jika:

- $a^d \equiv 1 \pmod n$, atau
- $a^{2^r d} \equiv -1 \pmod n$ untuk suatu $r$ dari $0$ sampai $s-1$.

Untuk bilangan komposit ganjil, paling banyak **seperempat** basis bisa menipu, termasuk pada bilangan Carmichael. Dengan 40 basis acak, peluang salah paling besar $4^{-40}$.

| Uji | Hasil "komposit" | Hasil "prima" |
|---|---|---|
| Coba bagi | Pasti | Pasti |
| Fermat | Pasti | Mungkin (bisa tertipu) |
| Miller-Rabin | Pasti | Hampir pasti |

Berikutnya: [Faktorisasi](faktorisasi.md).
