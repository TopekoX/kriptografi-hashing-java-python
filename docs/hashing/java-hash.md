# Java: Menghitung Hash

JDK menyediakan `MessageDigest`. Jalankan dari folder `examples/java`.

## Menghitung digest

```java
--8<-- "java/HashDasar.java:hash"
```

`HexFormat` (Java 17) menjaga nol di depan. Jika memakai `new BigInteger(1, hasil).toString(16)`, nol di depan hilang dan harus ditambahkan sendiri.

## Menghitung efek longsor

```java
--8<-- "java/HashDasar.java:longsor"
```

## Menjalankan

```java
--8<-- "java/HashDasar.java:utama"
```

```bash
java HashDasar.java
```

```text
1. Panjang keluaran selalu tetap
   MD5     : 128 bit  3e8c62b9f06b27137e3a9035c1d680fd...
   SHA-1   : 160 bit  ed1a30b3ac109fa36b580ea69c067d4f...
   SHA-256 : 256 bit  0338142cf8f01ebced44d299e5c84bb2...
   SHA-512 : 512 bit  619b0aab6ed6003a945cd6f565b0c1f6...
   SHA3-256: 256 bit  3454bd27c526deb4aff0aa2d743373b1...
2. Deterministik: true
3. Efek longsor
   0338142cf8f01ebced44d299e5c84bb24e16532c5965383e19ad55f582121322
   5f9997abad5a5c9cd9166d9d011396be7c59e1df7e24786ef773ce3e9b24ed7d
   Bit berbeda: 126 dari 256
```

??? example "Kode lengkap"
    ```java title="HashDasar.java"
    --8<-- "java/HashDasar.java"
    ```

Berikutnya: [Mencari Tabrakan](java-tabrakan.md).
