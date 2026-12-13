# Apa itu Vigenère Cipher?

Vigenère cipher adalah **cryptosystem simetris** (kunci rahasia) dari abad ke-16. Giovan Battista Bellaso menjelaskannya pada 1553, tetapi kemudian lebih dikenal dengan nama Blaise de Vigenère. Cipher ini ditemukan ulang beberapa kali, dan lama dianggap **tidak terpecahkan** hingga abad ke-19.

## Banyak Caesar cipher sekaligus

Kuncinya berupa kata, misalnya `KUNCI`. Setiap huruf kunci menentukan jarak geser satu huruf pesan:

| Huruf kunci | K | U | N | C | I |
|---|---:|---:|---:|---:|---:|
| Jarak geser | 10 | 20 | 13 | 2 | 8 |

Karena memakai beberapa pergeseran yang berselang-seling, ia disebut **cipher substitusi polialfabetik**. Caesar cipher bersifat **monoalfabetik**: satu huruf selalu berubah menjadi huruf yang sama.

## Ruang kunci

Untuk alfabet 26 huruf dan kunci sepanjang $n$ huruf:

$$
\text{jumlah kunci} = 26^n
$$

| Panjang kunci | Jumlah kemungkinan |
|---:|---:|
| 1 (sama dengan Caesar) | 26 |
| 3 | 17.576 |
| 6 | 308.915.776 |
| 10 | sekitar 141 triliun |

Setiap tambahan satu huruf melipatgandakan jumlahnya 26 kali, sehingga brute force menjadi jauh lebih berat.

!!! note "Ruang kunci besar bukan jaminan aman"
    Vigenère tetap bisa dipecahkan, karena kuncinya **berulang**. Metode **Kasiski** memanfaatkan pengulangan itu.

Berikutnya: [Enkripsi dan Dekripsi](enkripsi-dan-dekripsi.md).
