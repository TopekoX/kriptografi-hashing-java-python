# Ancaman Komputer Kuantum

!!! tip "Bahasa sederhananya"
    Sebagian algoritma sekarang akan rusak, sebagian hanya perlu kunci lebih panjang.

| Algoritma kuantum | Yang terdampak | Akibat |
|---|---|---|
| **Shor** | RSA, DH, ECC | Rusak |
| **Grover** | AES, hash | Pencarian kunci dipercepat; pakai ukuran lebih besar, misalnya AES-256 |

## Gagasan Shor

Memfaktorkan $n$ bisa diubah menjadi mencari **periode** $r$, yaitu pangkat terkecil dengan $a^r \equiv 1 \pmod n$. Jika $r$ genap, sering kali $\gcd(a^{r/2} - 1, n)$ adalah faktor $n$.

Contoh $n = 15$, $a = 7$: deretnya 7, 4, 13, 1, sehingga $r = 4$ dan $\gcd(7^2 - 1, 15) = 3$.

Komputer biasa butuh waktu sangat lama untuk mencari $r$ pada bilangan besar. Komputer kuantum bisa melakukannya dengan cepat; hanya bagian itulah yang butuh sifat kuantum.

## Mengapa bersiap sekarang?

Penyerang bisa **menyimpan data terenkripsi hari ini** untuk dibuka kelak (*harvest now, decrypt later*). Rahasia yang harus bertahan puluhan tahun sudah terancam, walaupun komputer kuantum sebesar itu belum ada.

## Penjelasan

**Periode** berarti panjang pengulangan. Deret $7, 4, 13, 1, 7, 4, 13, 1, \dots$ berulang tiap 4 angka. Jika periode diketahui, faktor $n$ bisa dihitung dengan FPB, yang sangat mudah.

**Simpan sekarang, buka kelak:** penyadap merekam surat terkunci hari ini lalu menunggu 15 tahun. Jika isinya rekam medis atau rahasia negara, isinya masih berharga saat itu.

Untuk data yang basi dalam seminggu, ancamannya jauh lebih kecil.

Berikutnya: [Contoh Perhitungan](contoh.md).
