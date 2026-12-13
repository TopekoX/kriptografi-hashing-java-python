# Java: Enkripsi dan Dekripsi

## Enkripsi

```java
--8<-- "java/DesCipher.java:enkripsi"
```

`doFinal` sekaligus menambahkan padding. Hasil berupa byte acak, sehingga diubah ke **Base64** agar bisa disimpan sebagai teks. Base64 hanyalah pengodean, bukan enkripsi.

## Dekripsi

```java
--8<-- "java/DesCipher.java:dekripsi"
```

IV diambil dari 8 byte pertama. Tanpa IV yang sama, blok pertama tidak akan kembali.

## Menjalankan

```java
--8<-- "java/DesCipher.java:utama"
```

```bash
java DesCipher.java
```

Contoh keluaran (berbeda setiap kali):

```text
Kunci     : qEUC8ag4KpE=
Ciphertext: 2/CFxtXwwalYPhCQnsN3AZzhW6NqJ8XF0m0y0vLfmiM=
Dekripsi  : Keamanan itu penting
```

??? example "DesCipher.java"
    ```java
    --8<-- "java/DesCipher.java"
    ```

Berikutnya: [Mode Operasi](java-mode.md).
