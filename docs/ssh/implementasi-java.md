# Implementasi Java

## Kunci dan sidik jari

```java
--8<-- "java/SshMini.java:kunci"
```

## Tanda tangan

```java
--8<-- "java/SshMini.java:tanda"
```

## Mengenali server

```java
--8<-- "java/SshMini.java:klien"
```

## Masuk dengan kunci

```java
--8<-- "java/SshMini.java:masuk"
```

## Menjalankan

```java
--8<-- "java/SshMini.java:utama"
```

```bash
java SshMini.java
```

```text
Sambungan 1     : baru, dicatat
Sambungan 2     : dikenal
Server ditukar  : BERUBAH, batalkan
Ani masuk       : true
Kunci asing     : false
Tanpa privat Ani: false
Cap lama dipakai: false
```

Server yang kuncinya ditukar langsung dikenali, dan hanya pemegang kunci privat Ani yang bisa masuk.

!!! warning
    Ini model alur masuk, **bukan** protokol SSH: tidak ada enkripsi sambungan.

??? example "Kode lengkap"
    ```java title="SshMini.java"
    --8<-- "java/SshMini.java"
    ```
