# Java: Operasi Titik

Jalankan dari folder `examples/java`.

## Kurva

```java
--8<-- "java/Ecc.java:kurva"
```

## Penjumlahan dan penggandaan

```java
--8<-- "java/Ecc.java:tambah"
```

## Double-and-add

```java
--8<-- "java/Ecc.java:kali"
```

## Menjalankan

```java
--8<-- "java/Ecc.java:daftar"
--8<-- "java/Ecc.java:utama"
```

```bash
java Ecc.java
```

```text
 1G = (5, 1)
 2G = (6, 3)
 3G = (10, 6)
 4G = (3, 1)
 5G = (9, 16)
 6G = (16, 13)
 7G = (0, 6)
 8G = (13, 7)
 9G = (7, 6)
10G = (7, 11)
11G = (13, 10)
12G = (0, 11)
13G = (16, 4)
14G = (9, 1)
15G = (3, 16)
16G = (10, 11)
17G = (6, 14)
18G = (5, 16)
19G = O
```

??? example "Kode lengkap"
    ```java title="Ecc.java"
    --8<-- "java/Ecc.java"
    ```

Berikutnya: [ECDH](java-ecdh.md).
