# Modulo dan Kongruensi

## Sisa bagi

$a \bmod m$ adalah **sisa** ketika $a$ dibagi $m$. Bilangan $m$ disebut **modulus**.

$$
9 = 2 \times 4 + 1 \;\Rightarrow\; 9 \bmod 4 = 1 \qquad 13 \bmod 10 = 3
$$

Aritmetika modular bekerja seperti **jam**: setelah mencapai modulus, hitungan kembali ke nol.

![Aritmetika modular seperti jam](../assets/images/modulo-jam.svg)

## Kongruensi

$a$ dan $b$ **kongruen** modulo $m$ jika sisa baginya sama:

$$
a \equiv b \pmod m
$$

Contoh: $17 \equiv 5 \pmod{12}$. Kongruensi bukan operasi, melainkan **hubungan** antara dua bilangan. Modulo $m$ membagi semua bilangan bulat ke dalam $m$ kelompok; modulo 2 misalnya memisahkan genap dan ganjil.

## Sifat yang sangat berguna

Sisa bagi boleh diambil di tengah perhitungan:

$$
(a \times b) \bmod m = \big((a \bmod m) \times (b \bmod m)\big) \bmod m
$$

Karena itu angka tidak perlu membengkak, sekalipun pangkatnya sangat besar.

!!! note
    Di Java, `-7 % 3` menghasilkan `-1`, sedangkan di Python `-7 % 3` menghasilkan `2`. Di Java pakai `Math.floorMod(-7, 3)` untuk mendapat `2`.

Berikutnya: [Bilangan Prima](prima.md).
