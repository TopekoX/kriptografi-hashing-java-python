# Implementasi Java

Jalankan dari folder `examples/java`.

## Pollard rho

```java
--8<-- "java/RsaPecahkan.java:rho"
```

## Faktorisasi Fermat

```java
--8<-- "java/RsaPecahkan.java:fermat"
```

## Menghitung kunci privat

```java
--8<-- "java/RsaPecahkan.java:privat"
```

## Akar pangkat tiga

```java
--8<-- "java/RsaPecahkan.java:akar"
```

## Menjalankan lima serangan

```java
--8<-- "java/RsaPecahkan.java:utama"
```

```bash
java RsaPecahkan.java
```

```text
1. Pollard rho: makin besar prima, makin banyak langkah
   prima 16 bit : 332 langkah, benar: true
   prima 24 bit : 2356 langkah, benar: true
   prima 32 bit : 40631 langkah, benar: true
   prima 40 bit : 900880 langkah, benar: true
2. Memecahkan pesan dengan memfaktorkan n
   Pesan  : AMAN?
3. Prima berdekatan, n 2048 bit
   Fermat : true dalam 1 langkah
4. Dua kunci memakai prima yang sama
   FPB(n1, n2) adalah faktornya: true
5. e = 3 tanpa padding
   Pesan  : PIN: 4821
```

??? example "Kode lengkap"
    ```java title="RsaPecahkan.java"
    --8<-- "java/RsaPecahkan.java"
    ```

## Latihan

1. Faktorkan 5959 dengan cara Fermat di kertas.
2. Pada serangan 1, tambahkan ukuran 48 bit. Bagaimana waktunya?
3. Pada serangan 3, perbesar jarak awal `q` dari `p` menjadi `10^300`. Apakah Fermat masih berhasil dalam sejuta langkah?

??? tip "Petunjuk"
    1\) $59 \times 101$. 2\) Jauh lebih lama, bisa puluhan detik atau lebih. 3\) Tidak.
