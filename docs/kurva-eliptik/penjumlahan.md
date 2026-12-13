# Penjumlahan Titik

"Menjumlahkan" titik bukan menjumlahkan koordinatnya, melainkan aturan geometris.

![Penjumlahan dan penggandaan titik](../assets/images/ecc-operasi.svg)

## Kasus khusus

- $P + O = P$, jadi $O$ berperan seperti angka nol.
- $P + (-P) = O$, dengan $-P = (x, -y)$.

## Rumus

Kemiringan garis $m$:

$$
m = \begin{cases}
\dfrac{y_2 - y_1}{x_2 - x_1} & \text{jika } P \ne Q \\[2ex]
\dfrac{3x_1^2 + a}{2y_1} & \text{jika } P = Q
\end{cases}
$$

Hasilnya:

$$
x_3 = m^2 - x_1 - x_2, \qquad y_3 = m(x_1 - x_3) - y_1
$$

Pada hitungan modulo $p$, "membagi" berarti mengalikan dengan [invers modular](../rsa/invers.md).

## Contoh

Kurva $y^2 = x^3 + 2x + 2 \pmod{17}$, titik $G = (5, 1)$. Hitung $2G$:

$$
m = (3 \cdot 5^2 + 2) \cdot (2 \cdot 1)^{-1} = 77 \cdot 9 \equiv 13
$$

$$
x_3 = 13^2 - 5 - 5 \equiv 6, \qquad y_3 = 13(5 - 6) - 1 \equiv 3
$$

Jadi $2G = (6, 3)$.

Berikutnya: [Double-and-Add](double-add.md).
