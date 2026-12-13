# Prima Berdekatan

!!! tip "Bahasa sederhananya"
    Jika dua prima terlalu dekat, mereka bisa ditebak dengan memulai pencarian dari **akar kuadrat** $n$.

Prima yang besar saja belum cukup. Jika $p$ dan $q$ **berdekatan**, $n$ bisa difaktorkan seketika.

## Faktorisasi Fermat

Setiap bilangan ganjil $n = p \cdot q$ bisa ditulis sebagai selisih dua kuadrat:

$$
n = a^2 - b^2 = (a-b)(a+b)
$$

Mulailah dari $a = \lceil \sqrt{n}\, \rceil$, lalu naikkan sampai $a^2 - n$ berupa kuadrat sempurna. Makin dekat $p$ dan $q$, makin sedikit langkahnya.

## Contoh: n = 8051

$$
\lceil \sqrt{8051}\, \rceil = 90, \qquad 90^2 - 8051 = 49 = 7^2
$$

$$
8051 = (90 - 7)(90 + 7) = 83 \times 97
$$

Hanya satu langkah. Hal yang sama terjadi pada $n$ 2048 bit jika kedua primanya hampir sama. Karena itu $p$ dan $q$ harus dipilih **secara acak dan terpisah**, bukan "cari prima setelah $p$".

## Penjelasan

**Gagasannya:** jika $p$ dan $q$ hampir sama, keduanya berada di sekitar $\sqrt{n}$. Untuk $n = 8051$, akarnya sekitar 89,7, sehingga primanya pasti dekat 90.

**Langkahnya:**

1. Ambil $a = 90$.
2. Hitung $a^2 - n = 8100 - 8051 = 49$.
3. Apakah 49 bilangan kuadrat? Ya, $7^2$.
4. Faktornya $90 - 7$ dan $90 + 7$.

Simbol $\lceil \; \rceil$ berarti dibulatkan ke atas.

Berikutnya: [Kesalahan Penerapan](kesalahan.md).
