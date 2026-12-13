# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    Semua langkah RSA dikerjakan dengan angka kecil, dari membuat kunci sampai membuka pesan.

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

## Penjelasan

**Baca tabel dari atas ke bawah**, tiap baris memakai hasil baris sebelumnya.

- $e = 17$ dipilih karena tidak punya faktor yang sama dengan 2668.
- $d = 157$ dipilih karena $17 \times 157 = 2669$, yang bersisa 1 jika dibagi 2668. Jadi $d$ "membatalkan" pekerjaan $e$.

**Huruf menjadi angka** lewat kode ASCII: `H` = 72. Komputer lalu memangkatkan 72 dengan 17 dan mengambil sisa bagi 2773, hasilnya 927. Angka 927 inilah yang dikirim.

Kalkulator biasa tidak sanggup menghitung $72^{17}$ langsung; program mengambil sisa bagi di setiap langkah agar angkanya tetap kecil.

Berikutnya: [Algoritma Euclidean](euclidean.md).
