# Java: Logaritma Diskret

Modulus contoh dibuat kecil agar cukup memakai `long`.

## Pangkat modular

```java
--8<-- "java/LogaritmaDiskret.java:pangkat"
```

## Brute force

```java
--8<-- "java/LogaritmaDiskret.java:brute"
```

## Baby-step giant-step

```java
--8<-- "java/LogaritmaDiskret.java:bsgs"
```

## Menjalankan

```java
--8<-- "java/LogaritmaDiskret.java:utama"
```

```bash
java LogaritmaDiskret.java
```

```text
6^7654321 mod 10000019 = 2286711
log_brute_force: c = 7654321, cocok = true
log_baby_giant: c = 7654321, cocok = true
```

## Latihan

1. Uji 1105 dan 1729 dengan Fermat dan Miller-Rabin. Keduanya bilangan Carmichael.
2. Ganti basis pada logaritma diskret menjadi 2. Mengapa `c` yang ditemukan bukan 7654321?
3. Hitung banyaknya langkah brute force dan baby-step giant-step, lalu bandingkan.

??? tip "Petunjuk"
    1\) Fermat tertipu untuk basis yang tidak punya faktor sama. 2\) 2 bukan akar primitif, sehingga ada pangkat lebih kecil yang hasilnya sama. 3\) Sekitar 7,6 juta melawan paling banyak sekitar 6.300.

??? example "LogaritmaDiskret.java"
    ```java
    --8<-- "java/LogaritmaDiskret.java"
    ```
