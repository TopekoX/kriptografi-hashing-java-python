# Java: Aritmetika RSA

Jalankan dari folder `examples/java`.

## Algoritma Euclidean

```java
--8<-- "java/RsaAritmetika.java:fpb"
```

## Invers modular dengan coba semua

```java
--8<-- "java/RsaAritmetika.java:brute"
```

## Euclidean diperluas

```java
--8<-- "java/RsaAritmetika.java:diperluas"
```

## Menjalankan

```java
--8<-- "java/RsaAritmetika.java:utama"
```

```bash
java RsaAritmetika.java
```

```text
FPB(1071, 462) = 21 21
Invers 17 mod 2668 (brute)     : 157
Invers 17 mod 2668 (diperluas) : 157
Invers 6 mod 15                : -1
fpbDiperluas(17, 2668)         : [1, 157, -1]
```

!!! tip
    `BigInteger` sudah menyediakan `gcd` dan `modInverse`.

Berikutnya: [RSA](java-rsa.md).
