# Java: Dekripsi

```java
--8<-- "java/VigenereCipher.java:dekripsi"
```

## Menguji

```java
--8<-- "java/VigenereCipher.java:utama"
```

```bash
java VigenereCipher.java
```

```text
Plaintext   : Kriptografi penting untuk mata uang kripto!
Ciphertext  : VLWSBZAEDOTUCHWDCAJIEHGXTKGOWJKOOQPKEELYDI!
Kunci benar : KRIPTOGRAFI PENTING UNTUK MATA UANG KRIPTO!
Kunci salah : IGMRPURDRJJTQCMCQW HSCXWGFXNJEANBLFJS BXRD!
```

Keluarannya sama dengan [versi Python](python-dekripsi.md).

??? example "VigenereCipher.java"
    ```java
    --8<-- "java/VigenereCipher.java"
    ```

## Latihan

1. Ubah program agar membaca pesan dan kunci dari pengguna.
2. Pakai kunci satu huruf, lalu bandingkan hasilnya dengan program Caesar cipher.
3. Enkripsi `AAAAAAAAAA` dengan kunci `KUNCI`. Pola apa yang terlihat, dan apa artinya bagi penyerang?

??? tip "Petunjuk latihan 3"
    Ciphertext berulang setiap lima karakter, sama dengan panjang kunci.
