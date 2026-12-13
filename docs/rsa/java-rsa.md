# Java: RSA

## Membuat kunci

`probablePrime` menghasilkan bilangan yang hampir pasti prima.

```java
--8<-- "java/RsaDasar.java:kunci"
```

## Enkripsi dan dekripsi

```java
--8<-- "java/RsaDasar.java:enkripsi"
```

Dua jebakan `BigInteger`: `new BigInteger(byte[])` bisa membaca pesan sebagai bilangan **negatif**, dan `toByteArray` bisa menambahkan byte nol di depan.

## Menjalankan

```java
--8<-- "java/RsaDasar.java:utama"
```

```bash
java RsaDasar.java
```

```text
Kecil: 'H' = 72 -> c = 927 -> H
Panjang n (bit): 2048
Hasil dekripsi : Rapat pukul tujuh di ruang biasa
Deterministik  : true
```

??? example "Kode lengkap"
    ```java title="RsaDasar.java"
    --8<-- "java/RsaDasar.java"
    ```

Berikutnya: [Enkripsi Hibrida](java-hibrida.md).
