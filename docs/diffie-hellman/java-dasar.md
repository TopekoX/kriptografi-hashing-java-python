# Java: Pertukaran Kunci

Angka besar memakai `BigInteger`.

## Tiga fungsi inti

```java
--8<-- "java/DiffieHellman.java:inti"
```

!!! danger "Pakai `SecureRandom`"
    `java.util.Random` bisa ditebak. Jika kunci privat tertebak, seluruh pertukaran tidak ada gunanya.

## Memeriksa akar primitif

```java
--8<-- "java/DiffieHellman.java:primitif"
```

## Menjalankan

```java
--8<-- "java/DiffieHellman.java:utama"
```

```bash
java DiffieHellman.java
```

```text
Alice mengirim A = 8
Bob mengirim B   = 19
Alice menghitung : 2
Bob menghitung   : 2
Akar primitif 23 : [5, 7, 10, 11, 14, 15, 17, 19, 20, 21]
```

??? example "DiffieHellman.java"
    ```java
    --8<-- "java/DiffieHellman.java"
    ```

Berikutnya: [Pustaka Standar](java-standar.md).
