# Algoritma ElGamal

!!! tip "Bahasa sederhananya"
    Pesan ditutupi dengan **mengalikannya dengan sebuah angka rahasia** yang hanya bisa dibentuk ulang oleh penerima.

Parameter publik: bilangan prima $p$ dan pembangkit $g$.

## Membuat kunci

Penerima memilih bilangan rahasia $x$, lalu mengumumkan:

$$
h = g^x \bmod p
$$

## Enkripsi

Pengirim memilih bilangan acak **baru** $k$:

$$
c_1 = g^k \bmod p \qquad c_2 = m \cdot h^k \bmod p
$$

## Dekripsi

$$
m = c_2 \cdot (c_1^{x})^{-1} \bmod p
$$

Ini berhasil karena $c_1^x = g^{kx} = h^k$, sehingga faktor yang menutupi $m$ bisa dibuang.

```mermaid
sequenceDiagram
    participant A as Pengirim
    participant B as Penerima
    B->>A: h = g^x mod p
    A->>A: pilih k acak
    A->>B: c1 = g^k, c2 = m·h^k
    B->>B: m = c2 / c1^x
```

Sebenarnya ini Diffie-Hellman: $h^k$ adalah rahasia bersama, yang langsung dipakai untuk menutupi pesan.

## Penjelasan

**Tiga tahap, siapa melakukan apa:**

| Tahap | Pelaku | Hasil |
|---|---|---|
| Buat kunci | Penerima, sekali saja | $h$ |
| Enkripsi | Pengirim, tiap pesan | $c_1$ dan $c_2$ |
| Dekripsi | Penerima | $m$ |

**Analogi:** pesan dimasukkan ke dalam cat penutup ($h^k$). Bersama surat dikirim "resep separuh" ($c_1$). Hanya penerima yang punya separuh lainnya ($x$) untuk meracik cat yang sama dan menghapusnya.

Lambang $(\dots)^{-1}$ berarti [invers modular](../rsa/invers.md), yaitu cara "membagi" dalam hitungan sisa.

Berikutnya: [Mengapa Berhasil](mengapa.md).
