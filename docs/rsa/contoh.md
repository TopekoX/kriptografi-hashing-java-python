# Contoh Perhitungan

Angka sengaja dibuat kecil agar bisa dihitung ulang.

| Langkah | Perhitungan | Hasil |
|---|---|---|
| Pilih prima | $p = 47$, $q = 59$ | |
| Modulus | $47 \times 59$ | $n = 2773$ |
| Phi | $46 \times 58$ | $\varphi = 2668$ |
| Eksponen publik | $\text{FPB}(17, 2668) = 1$ | $e = 17$ |
| Eksponen privat | $17 \times 157 = 2669 \equiv 1$ | $d = 157$ |

Kunci publik: $(17, 2773)$. Kunci privat: $(157, 2773)$.

## Mengirim huruf H

Kode ASCII huruf `H` adalah 72.

$$
c = 72^{17} \bmod 2773 = 927
$$

$$
m = 927^{157} \bmod 2773 = 72
$$

Hasilnya kembali menjadi `H`.

!!! danger "Jangan mengenkripsi per huruf"
    Jika setiap huruf dienkripsi sendiri, huruf yang sama selalu menghasilkan angka yang sama. Sandi itu bisa dipecahkan dengan [analisis frekuensi](../memecahkan-caesar/index.md), sebesar apa pun kuncinya.

Berikutnya: [Algoritma Euclidean](euclidean.md).
