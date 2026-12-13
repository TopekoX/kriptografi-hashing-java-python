# Java: Enkripsi

## Alfabet

```java
--8<-- "java/VigenereCipher.java:alfabet"
```

## Memeriksa kunci

```java
--8<-- "java/VigenereCipher.java:kunci"
```

`allMatch` memastikan setiap karakter kunci ada di alfabet. Kunci yang tidak sah dilaporkan dengan `IllegalArgumentException`.

## Method enkripsi

```java
--8<-- "java/VigenereCipher.java:enkripsi"
```

1. Pesan dan kunci diubah ke huruf besar.
2. Untuk setiap karakter, indeksnya ditambah indeks huruf kunci.
3. Hasilnya diambil modulo 27.
4. `posisiKunci` maju, lalu kembali ke 0 setelah kunci habis.

Berikutnya: [Dekripsi](java-dekripsi.md).
