# Java: Enkripsi dan Dekripsi

Java menyediakan AES di `javax.crypto`. Strukturnya hampir sama dengan [versi DES](../des/java-enkripsi.md).

## Kunci

```java
--8<-- "java/AesCipher.java:kunci"
```

## Enkripsi

```java
--8<-- "java/AesCipher.java:enkripsi"
```

IV 16 byte dibuat baru untuk setiap pesan dan ditempel di depan ciphertext.

## Dekripsi

```java
--8<-- "java/AesCipher.java:dekripsi"
```

## Menjalankan

```java
--8<-- "java/AesCipher.java:utama"
```

```bash
java AesCipher.java
```

Contoh keluaran (berbeda setiap kali):

```text
Kunci     : yyWmEQe6OfcVsbaJp2/FF/yZCdbs82oToFSnZySRKhY=
Ciphertext: 8faD+qu5XlweOeEqvdVlFu8ZZBpXJ4Faq56JaF1hmrl7bUgDFBMQP3qzd80mBUZI
Dekripsi  : Keamanan itu penting
```

!!! note
    Nama `PKCS5Padding` di Java dipertahankan karena alasan sejarah. Untuk AES yang berjalan sebenarnya PKCS#7 (blok 16 byte).

??? example "AesCipher.java"
    ```java
    --8<-- "java/AesCipher.java"
    ```

Berikutnya: [Mode Operasi](java-mode.md).
