# Algoritma RSA

!!! tip "Bahasa sederhananya"
    RSA membuat sepasang kunci dari dua bilangan prima rahasia. Mengunci dan membuka sama-sama dilakukan dengan **memangkatkan lalu mengambil sisa bagi**.

## Membuat kunci

```mermaid
flowchart TD
    A["Pilih dua prima besar p dan q"] --> B["n = p × q"]
    B --> C["φ = (p − 1)(q − 1)"]
    C --> D["Pilih e yang relatif prima dengan φ"]
    D --> E["d = invers modular dari e terhadap φ"]
    E --> F["Publik: (e, n) · Privat: (d, n)"]
```

- $p$ dan $q$ dicari dengan [uji Miller-Rabin](../aritmetika-modular/uji-prima.md).
- $e$ hampir selalu **65537**.
- $d$ memenuhi $e \cdot d \equiv 1 \pmod{\varphi(n)}$.
- $p$, $q$, dan $\varphi(n)$ harus dirahasiakan atau dibuang.

## Enkripsi dan dekripsi

Pesan diubah menjadi bilangan $m$ dengan $0 \le m < n$.

$$
c = m^e \bmod n \qquad\qquad m = c^d \bmod n
$$

Keduanya hanya [eksponensiasi modular](../aritmetika-modular/modulo.md).

## Mengapa hasilnya kembali?

Karena $e \cdot d = 1 + k\,\varphi(n)$ untuk suatu bilangan bulat $k$:

$$
c^d = m^{ed} = m \cdot \left(m^{\varphi(n)}\right)^k \equiv m \cdot 1^k = m \pmod n
$$

Langkah ini memakai teorema Euler. Untuk $m$ yang tidak relatif prima dengan $n$, hasilnya tetap benar; pembuktiannya memakai teorema sisa Cina.

## Ukuran kunci

"RSA 2048 bit" berarti **$n$** berukuran 2048 bit, sehingga $p$ dan $q$ masing-masing sekitar 1024 bit. Saat ini 2048 bit adalah batas minimum; 3072 bit dianjurkan untuk data yang harus aman lama.

## Penjelasan

**Peran tiap huruf:**

| Huruf | Nama | Boleh diketahui? |
|---|---|---|
| $p, q$ | Dua prima | Tidak |
| $n$ | Modulus | Ya |
| $\varphi$ | Phi dari $n$ | Tidak |
| $e$ | Pangkat pengunci | Ya |
| $d$ | Pangkat pembuka | Tidak |

**Urutan cerita:** Bob membuat kunci, lalu mengumumkan $(e, n)$. Alice menghitung $c = m^e \bmod n$ dan mengirim $c$. Bob menghitung $c^d \bmod n$ dan mendapat $m$ kembali.

Bagian "mengapa hasilnya kembali" adalah pembuktian matematis. Pemula boleh melewatinya dulu dan mencoba [contoh angkanya](contoh.md).

Berikutnya: [Contoh Perhitungan](contoh.md).
