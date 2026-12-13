# Implementasi Java

## Mencari faktor dari periode

```java
--8<-- "java/PascaKuantum.java:shor"
```

## Tanda tangan Lamport

```java
--8<-- "java/PascaKuantum.java:lamport"
```

## Enkripsi LWE

```java
--8<-- "java/PascaKuantum.java:lwe"
```

## Menjalankan

```java
--8<-- "java/PascaKuantum.java:utama"
```

```bash
java PascaKuantum.java
```

```text
Periode 7 mod 15   : r = 4, faktor 3 dan 5
Periode 3 mod 3233 : r = 260, faktor 53 dan 61
Tanda tangan       : 8192 byte
Awal tanda tangan  : 985b00a56bd1b5115a63f47ff8346aa6
Pesan asli         : true
Pesan diubah       : false
Bocor jika kunci dipakai 2x: 118 dari 256 posisi
Bit terenkripsi    : 32
Dekripsi LWE       : HALO
```

## Latihan

1. Cari periode $2^r \bmod 21$, lalu cari faktornya.
2. Pada LWE, apa yang terjadi jika galatnya diperbesar menjadi ratusan?

??? tip "Petunjuk"
    1\) r = 6; gcd(2³ − 1, 21) = 7, faktor lainnya 3. 2\) Jumlah galat bisa melewati q/4 sehingga dekripsi salah.
