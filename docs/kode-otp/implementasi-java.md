# Implementasi Java

## Dari penghitung ke kode

```java
--8<-- "java/Totp.java:hotp"
```

## Berdasarkan waktu

```java
--8<-- "java/Totp.java:totp"
```

## Isi kode QR

```java
--8<-- "java/Totp.java:qr"
```

## Menjalankan

```java
--8<-- "java/Totp.java:utama"
```

```bash
java Totp.java
```

```text
Uji RFC 6238  : 94287082
Waktu 59      : 287082
Waktu 60      : 359152
Diperiksa 75  : true
Diperiksa 125 : false
otpauth://totp/TokoContoh:ani?secret=GEZDGNBVGY3TQOJQGEZDGNBVGY3TQOJQ&issuer=TokoContoh
Kode sekarang : 6 digit
```

Kode pada detik ke-59 sama dengan kode uji di dokumen standar. Baris terakhir memakai kunci acak.

!!! warning
    Di aplikasi nyata, tambahkan pembatasan percobaan dan tolak kode yang sudah dipakai.

??? example "Kode lengkap"
    ```java title="Totp.java"
    --8<-- "java/Totp.java"
    ```
