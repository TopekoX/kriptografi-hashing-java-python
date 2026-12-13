# Implementasi Java

## Kunci, enkripsi, dekripsi

```java
--8<-- "java/ElGamal.java:dasar"
```

## Menyerang k yang terulang

```java
--8<-- "java/ElGamal.java:k_ulang"
```

## Menjalankan

```java
--8<-- "java/ElGamal.java:utama"
```

```bash
java ElGamal.java
```

```text
Kunci publik h : 132
Ciphertext     : 29 375
Dekripsi       : 100
c2 dikali 2    : 200
Pesan kedua    : 331
Panjang prima  : 2048 bit
Dekripsi       : Rapat pukul tujuh
Dua ciphertext sama? false
```

## Latihan

1. Dengan contoh kecil, ubah `k` menjadi 214. Apakah dekripsi tetap 100?
2. Mengapa pesan harus lebih kecil daripada `p`?

??? tip "Petunjuk"
    1\) Ya, hanya ciphertext yang berubah. 2\) Semua hitungan dilakukan modulo `p`, sehingga `m` dan `m + p` tidak bisa dibedakan.
