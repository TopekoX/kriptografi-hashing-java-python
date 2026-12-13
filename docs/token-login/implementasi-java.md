# Implementasi Java

## Base64URL

```java
--8<-- "java/TokenJwt.java:base64"
```

## Membuat token

```java
--8<-- "java/TokenJwt.java:buat"
```

## Memeriksa token

```java
--8<-- "java/TokenJwt.java:periksa"
```

## Menebak kunci lemah

```java
--8<-- "java/TokenJwt.java:serang"
```

## Menjalankan

```java
--8<-- "java/TokenJwt.java:utama"
```

```bash
java TokenJwt.java
```

```text
Token : eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJhbmkiLCJwZXJhbiI6InBlbGFuZ2dhbiIsImV4cCI6MjAwMH0.ARrZ8x3XITLeiBnOC292gV8ahPLlN2D-ozlJdU3p4Vs
Isi   : {"sub":"ani","peran":"pelanggan","exp":2000}
Asli            : sah
Lewat waktu     : kedaluwarsa
Isi diubah      : tanda tidak cocok
Algoritma none  : tanda tidak cocok
Kunci ditemukan : rahasia123
```

Perubahan isi dan algoritma `none` ditolak, tetapi kunci `rahasia123` langsung tertebak.

!!! warning
    Hanya untuk belajar. Di aplikasi nyata pakai pustaka JWT yang teruji dan kunci acak minimal 32 byte.

??? example "Kode lengkap"
    ```java title="TokenJwt.java"
    --8<-- "java/TokenJwt.java"
    ```
