# Java: Jabat Tangan Mini

Gabungan [ECDH](../kurva-eliptik/java-ecdh.md), tanda tangan ECDSA, dan AES-GCM.

## Jabat tangan

```java
--8<-- "java/TlsMini.java:jabat"
```

## Mengirim data

```java
--8<-- "java/TlsMini.java:data"
```

## Menjalankan

```java
--8<-- "java/TlsMini.java:utama"
```

```bash
javac -d out EcdhStandar.java TlsMini.java
java -cp out TlsMini
```

```text
Kunci sesi sama : true
Server membaca  : GET /saldo
Server palsu    : Server tidak bisa dipercaya
```

!!! warning
    Ini hanya model untuk memahami alurnya, **bukan** TLS. Tidak ada sertifikat, negosiasi, atau pencegahan pengulangan pesan. Di aplikasi nyata pakai pustaka TLS.

??? example "Kode lengkap"
    ```java title="TlsMini.java"
    --8<-- "java/TlsMini.java"
    ```

Berikutnya: [RC4 dan WEP](java-wep.md).
