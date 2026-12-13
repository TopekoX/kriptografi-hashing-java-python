# Implementasi Java

## Menyepakati rahasia

```java
--8<-- "java/UjungKeUjung.java:sepakat"
```

## Roda gigi

```java
--8<-- "java/UjungKeUjung.java:putar"
```

## Mengunci pesan

```java
--8<-- "java/UjungKeUjung.java:kunci"
```

## Nomor aman

```java
--8<-- "java/UjungKeUjung.java:aman"
```

## Menjalankan

```java
--8<-- "java/UjungKeUjung.java:utama"
```

```bash
java UjungKeUjung.java
```

```text
Rahasia sama   : true
Nomor aman     : 30404 38348
Server melihat 02d514f58a4fd2af  Budi membaca: Halo Budi
Server melihat 669c83f3f0975b4c  Budi membaca: Halo Budi
Server melihat 7a6983b5ff115acb  Budi membaca: Besok jadi?
Kunci berbeda  : true
Paket diubah   : null
Nomor disusupi : 87330 18575
```

Dua pesan `Halo Budi` terlihat berbeda di server, karena kuncinya berbeda.

!!! warning
    Cipher dan prima di sini mainan. Jangan dipakai untuk pesan sungguhan; gunakan pustaka protokol Signal atau yang setara.

??? example "Kode lengkap"
    ```java title="UjungKeUjung.java"
    --8<-- "java/UjungKeUjung.java"
    ```
