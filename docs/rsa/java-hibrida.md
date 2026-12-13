# Java: Enkripsi Hibrida

JDK sudah menyediakan RSA-OAEP dan AES-GCM, jadi tidak perlu pustaka tambahan.

## RSA-OAEP

```java
--8<-- "java/RsaHibrida.java:oaep"
```

Parameternya ditulis lengkap agar hash utama dan MGF1 sama-sama memakai SHA-256. Jika hanya menyebut nama algoritma, bawaan JDK untuk MGF1 bisa berbeda.

## Mengirim dan menerima

```java
--8<-- "java/RsaHibrida.java:hibrida"
```

## Menjalankan

```java
--8<-- "java/RsaHibrida.java:utama"
```

```bash
java RsaHibrida.java
```

```text
Panjang pesan          : 390 byte
Kunci sesi terenkripsi : 256 byte
Pesan diterima utuh    : true
Ciphertext diubah      : Pesan telah diubah
```

??? example "Kode lengkap"
    ```java title="RsaHibrida.java"
    --8<-- "java/RsaHibrida.java"
    ```

## Latihan

1. Buat kunci dengan `p = 61`, `q = 53`, `e = 17`. Berapa `d`?
2. Pada `RsaDasar`, enkripsi pesan 300 karakter. Apa yang terjadi?
3. Panggil `kirim` dua kali dengan pesan yang sama. Apakah hasilnya sama?

??? tip "Petunjuk"
    1\) 2753. 2\) Galat "Pesan terlalu panjang". 3\) Tidak, karena kunci sesi, nonce, dan isian OAEP acak.
