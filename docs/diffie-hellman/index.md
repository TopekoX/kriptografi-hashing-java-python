# Pertukaran Kunci Diffie-Hellman

[AES](../aes/index.md) membutuhkan kunci yang sama di kedua sisi. Bagaimana menyepakatinya lewat saluran yang disadap? **Diffie-Hellman** (1976), karya Whitfield Diffie dan Martin Hellman dengan gagasan dari Ralph Merkle, menyelesaikannya.

!!! note
    Diffie-Hellman **tidak mengenkripsi pesan**. Ia hanya membuat kedua pihak memiliki rahasia yang sama, yang kemudian dipakai sebagai kunci cipher simetris.

## Isi bab

**Teori**

1. [Gagasan Dasar](gagasan.md)
2. [Algoritma](algoritma.md)
3. [Contoh Perhitungan](contoh.md)
4. [Prima dan Akar Primitif](parameter.md)
5. [Kuis](kuis.md)

**Implementasi Python**

1. [Pertukaran Kunci](python-dasar.md)
2. [Ukuran Nyata](python-2048.md)

**Implementasi Java**

1. [Pertukaran Kunci](java-dasar.md)
2. [Pustaka Standar](java-standar.md)
