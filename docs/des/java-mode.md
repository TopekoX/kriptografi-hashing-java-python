# Java: Mode Operasi

```java
--8<-- "java/ModeDes.java:utama"
```

```bash
java ModeDes.java
```

```text
ECB: a82f26fbdc92ad1f a82f26fbdc92ad1f a82f26fbdc92ad1f fd2a7b6e769f4905
CBC: 6a5a7534ab91247b a9c9fc10c4f9f09d 37c75fbab57e9da2 23e922193ca2d00e
Dekripsi: TRANSFERTRANSFERTRANSFER
```

Baris ECB **sama persis** dengan hasil [versi Python](python-mode.md), tanda implementasi kita sesuai standar. Baris CBC berbeda karena IV-nya acak.

??? example "ModeDes.java"
    ```java
    --8<-- "java/ModeDes.java"
    ```

## Latihan

1. Ubah satu byte pesan di blok pertama. Berapa blok ciphertext yang berubah pada ECB dan pada CBC (dengan IV tetap)?
2. Ubah satu bit plaintext pada `des.py` dan bandingkan ciphertext-nya. Berapa bit yang berbeda?
3. Ganti `DES` menjadi `AES`. Apa yang harus disesuaikan pada panjang IV?

??? tip "Petunjuk"
    1\) ECB hanya satu blok; CBC semua blok sesudahnya. 2\) Sekitar separuh dari 64 bit (*efek longsor*). 3\) Blok AES 16 byte, jadi IV juga 16 byte.
