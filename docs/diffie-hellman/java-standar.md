# Java: Pustaka Standar

Untuk aplikasi nyata, gunakan `KeyAgreement` bawaan Java.

## Menyepakati kunci

```java
--8<-- "java/DhStandar.java:sepakat"
```

## Menjalankan

```java
--8<-- "java/DhStandar.java:utama"
```

```bash
java DhStandar.java
```

Contoh keluaran (berbeda setiap kali):

```text
Kunci Alice : 34295e4c3a876eb12a691e10e3a788244f80b8e94edefac7b7c6abcd20cf1e02
Kunci Bob   : 34295e4c3a876eb12a691e10e3a788244f80b8e94edefac7b7c6abcd20cf1e02
Sama        : true
```

!!! warning
    Contoh ini tidak memeriksa **siapa** pemilik kunci publik yang diterima. Tanpa autentikasi, penyerang bisa berada di tengah. Itu dibahas pada bab berikutnya.

Di HTTPS masa kini dipakai varian kurva eliptik (**ECDHE**), dengan kunci baru untuk setiap sesi.

??? example "DhStandar.java"
    ```java
    --8<-- "java/DhStandar.java"
    ```

## Latihan

1. Ganti `p = 23` dengan `p = 10000019` dan `g = 6`, lalu cari rahasia Alice dengan [baby-step giant-step](../aritmetika-modular/java-logaritma.md).
2. Coba `g = 22` untuk `p = 23`. Berapa kemungkinan nilai `K`?
3. Gunakan kunci 256 bit hasil kesepakatan untuk mengenkripsi pesan dengan AES-GCM.

??? tip "Petunjuk"
    2\) Hanya dua: 1 dan 22. 3\) Bungkus byte hasil `sepakati` dengan `SecretKeySpec`, lihat [bab AES](../aes/java-gcm.md).
