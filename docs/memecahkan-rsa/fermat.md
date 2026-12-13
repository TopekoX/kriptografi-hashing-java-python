# Prima Berdekatan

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

Berikutnya: [Kesalahan Penerapan](kesalahan.md).
