# Java: Enkripsi dan Dekripsi

## Alfabet

```java
--8<-- "java/OneTimePad.java:alfabet"
```

## Enkripsi dan dekripsi

```java
--8<-- "java/OneTimePad.java:sandi"
```

Kunci berupa array `int` sepanjang pesan. `Math.floorMod` menjaga hasil dekripsi tidak negatif.

## Menjalankan

```java
--8<-- "java/OneTimePad.java:utama"
```

```bash
javac PembangkitKunci.java OneTimePad.java
java OneTimePad
```

Contoh keluaran (berbeda setiap kali):

```text
Plaintext : KRIPTOGRAFI PENTING UNTUK MATA UANG KRIPTO
Kunci     : [1, 18, 24, 5, 15, 9, 20, 14, 3, 23, 25, 3] ...
Ciphertext: LIFUHX EDBGCHNATPMZKNGG  HLLCJHPMGXWKNJQPG
Dekripsi  : KRIPTOGRAFI PENTING UNTUK MATA UANG KRIPTO
```

??? example "OneTimePad.java"
    ```java
    --8<-- "java/OneTimePad.java"
    ```

Berikutnya: [Pengujian](java-pengujian.md).
