# RSA

**RSA** adalah kriptografi asimetris yang diperkenalkan pada 1977 oleh **Rivest, Shamir, dan Adleman**. Kunci publik dipakai untuk mengunci, kunci privat untuk membuka.

Keamanannya bertumpu pada [faktorisasi](../aritmetika-modular/faktorisasi.md): mengalikan dua bilangan prima besar sangat mudah, tetapi menemukan kembali kedua prima itu dari hasil kalinya sangat sulit.

!!! warning "Untuk belajar"
    RSA buatan sendiri pada bab ini dipakai untuk memahami cara kerjanya. Untuk data sungguhan, pakai pustaka kriptografi yang sudah teruji.

## Isi bab

**Teori**

1. [Fungsi Phi Euler](phi.md)
2. [Algoritma RSA](algoritma.md)
3. [Contoh Perhitungan](contoh.md)
4. [Algoritma Euclidean](euclidean.md)
5. [Invers Modular](invers.md)
6. [Euclidean Diperluas](diperluas.md)
7. [Enkripsi Hibrida dan OAEP](hibrida.md)
8. [Kuis](kuis.md)

**Implementasi**

1. Python: [Aritmetika](python-aritmetika.md), [RSA](python-rsa.md), [Hibrida](python-hibrida.md)
2. Java: [Aritmetika](java-aritmetika.md), [RSA](java-rsa.md), [Hibrida](java-hibrida.md)
