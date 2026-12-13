# Implementasi Java

Jalankan dari folder `examples/java`. Kedua program memakai AES bawaan Java.

## 1. Mengukur efek longsor

```java
--8<-- "java/LongsorAes.java:dasar"
--8<-- "java/LongsorAes.java:longsor"
--8<-- "java/LongsorAes.java:utama"
```

```bash
java LongsorAes.java
```

```text
Ubah 1 bit plaintext: 63.3 dari 128 bit berubah
Ubah 1 bit kunci    : 63.9 dari 128 bit berubah
```

Angkanya sama persis dengan versi Python. Untuk melihat penyebaran per ronde, gunakan versi Python, karena pustaka Java tidak membuka keadaan antar-ronde.

## 2. Brute force skala kecil

```java
--8<-- "java/PecahkanAes.java:cari"
--8<-- "java/PecahkanAes.java:utama"
```

```bash
java PecahkanAes.java
```

```text
Kunci ditemukan: kunci-rahasia-AB
Percobaan      : 323
Laju           : 90092 kunci/detik
Seluruh 2^128  : 1.2e+26 tahun
```

??? example "Kode lengkap"
    ```java title="LongsorAes.java"
    --8<-- "java/LongsorAes.java"
    ```

    ```java title="PecahkanAes.java"
    --8<-- "java/PecahkanAes.java"
    ```

## Latihan

1. Ganti AES dengan DES pada uji longsor. Berapa rata-rata bit yang berubah dari 64?
2. Lakukan uji longsor pada [Vigenère](../vigenere-cipher/index.md): berapa huruf yang berubah?
3. Perbesar bagian kunci yang dicari menjadi 16 bit. Berapa kali lebih lama paling buruknya?

??? tip "Petunjuk"
    1\) Sekitar 32; sesuaikan panjang blok dan kunci menjadi 8 byte. 2\) Hanya satu. 3\) 16 kali.
