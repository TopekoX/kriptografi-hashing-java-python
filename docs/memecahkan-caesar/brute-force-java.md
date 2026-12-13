# Brute Force di Java

Class ini memakai `CaesarCipher` dari [bab sebelumnya](../caesar-cipher/java-dekripsi.md).

## Mencoba semua kunci

```java
--8<-- "java/BruteForce.java:pecahkan"
```

Perulangan berjalan sebanyak panjang alfabet. `printf` dengan `%2d` membuat nomor kunci rata kanan.

## Menjalankan

```java
--8<-- "java/BruteForce.java:utama"
```

Karena memakai dua file, kompilasi keduanya lebih dulu:

```bash
javac CaesarCipher.java BruteForce.java
java BruteForce
```

Sebagian keluarannya:

```text
Kunci  8: VHUDQJCEHQWHQJCVDDWCIDMDU
Kunci  9: UGTCPIBDGPVGPIBUCCVBHCLCT
Kunci 10: TFSBOHACFOUFOHATBBUAGBKBS
Kunci 11: SERANG BENTENG SAAT FAJAR
Kunci 12: RDQ MFZADMSDMFZR  SZE I Q
Kunci 13: QCPZLEY CLRCLEYQZZRYDZHZP
```

??? example "BruteForce.java"
    ```java
    --8<-- "java/BruteForce.java"
    ```

Berikutnya: [Apa itu Analisis Frekuensi?](analisis-frekuensi.md).
