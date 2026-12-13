# Mengapa Dekripsi Berhasil?

!!! tip "Bahasa sederhananya"
    Halaman ini menunjukkan bahwa penutup yang dipasang pengirim **persis sama** dengan yang dilepas penerima, sehingga pesan kembali utuh.

## Pembuktian

$$
c_2 \cdot (c_1^{x})^{-1}
= m \cdot h^k \cdot (g^{kx})^{-1}
= m \cdot g^{xk} \cdot g^{-kx}
= m \pmod p
$$

Pengirim menghitung rahasia sebagai $h^k$, penerima sebagai $c_1^x$. Keduanya sama dengan $g^{xk}$.

## Invers tanpa Euclidean

Menurut [teorema Fermat](../aritmetika-modular/prima.md), $c^{p-1} \equiv 1 \pmod p$. Jadi:

$$
(c_1^x)^{-1} \equiv c_1^{\,p-1-x} \pmod p
$$

## Menghitung pangkat besar

$2^{127} \bmod 467$ tidak dihitung dengan 126 perkalian. Tulis 127 dalam biner (`1111111`), lalu untuk tiap bit: **kuadratkan**, dan jika bitnya 1, **kalikan 2**.

| Bit ke | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
|---|---|---|---|---|---|---|---|
| Nilai mod 467 | 2 | 8 | 128 | 78 | 26 | 418 | **132** |

Cara ini (*square and multiply*) membuat pangkat 2048 bit pun selesai dalam beberapa ribu perkalian.

## Mengapa penyerang tidak bisa?

Ia melihat $h = g^x$ dan $c_1 = g^k$, tetapi membutuhkan $g^{xk}$. Sejauh yang diketahui, satu-satunya jalan adalah mencari [logaritma diskret](../aritmetika-modular/logaritma-diskret.md).

## Penjelasan

**Intinya dalam satu kalimat:** $(g^x)^k$ dan $(g^k)^x$ adalah angka yang sama, karena urutan pangkat tidak berpengaruh.

**Contoh angka kecil** ($g = 2$, $x = 3$, $k = 4$): $h = 8$, pengirim menghitung $8^4 = 4096$. Penerima punya $c_1 = 16$, menghitung $16^3 = 4096$. Sama.

**Kuadratkan-dan-kalikan:** pada tabel, tiap kolom mengambil nilai sebelumnya, dikuadratkan, lalu dikali 2, lalu diambil sisanya. Kolom kedua: $2^2 = 4$, kali 2 = 8.

Berikutnya: [Contoh Perhitungan](contoh.md).
