# Java: Mencari Tabrakan

## Memotong digest

```java
--8<-- "java/HashTabrakan.java:potong"
```

## Serangan ulang tahun

```java
--8<-- "java/HashTabrakan.java:tabrakan"
```

## Preimage kedua

```java
--8<-- "java/HashTabrakan.java:kedua"
```

## Peluang ulang tahun

```java
--8<-- "java/HashTabrakan.java:peluang"
```

## Menjalankan

```java
--8<-- "java/HashTabrakan.java:utama"
```

```bash
java HashTabrakan.java
```

```text
1. Paradoks ulang tahun
   10 orang: 11.7%
   23 orang: 50.7%
   50 orang: 97.0%
   70 orang: 99.9%
2. Tabrakan (dua pesan bebas)
   16 bit: 289 percobaan  (pesan-104 = pesan-288)
   24 bit: 3300 percobaan  (pesan-1775 = pesan-3299)
   32 bit: 143013 percobaan  (pesan-7086 = pesan-143012)
   40 bit: 1690953 percobaan  (pesan-1055517 = pesan-1690952)
3. Pesan kedua (satu pesan sudah ditentukan)
   12 bit: 366 percobaan  (pesan-365)
   16 bit: 101081 percobaan  (pesan-101080)
   20 bit: 1690396 percobaan  (pesan-1690395)
```

??? example "Kode lengkap"
    ```java title="HashTabrakan.java"
    --8<-- "java/HashTabrakan.java"
    ```

## Latihan

1. Pada `HashDasar`, ubah huruf pertama pesan menjadi huruf kecil. Berapa bit yang berbeda?
2. Tambahkan ukuran 48 bit pada pencarian tabrakan. Berapa perkiraan percobaannya?
3. Hitung berapa orang diperlukan agar peluang ulang tahun sama mencapai 99%.

??? tip "Petunjuk"
    1\) Sekitar separuh dari 256. 2\) Sekitar $2^{24}$, yaitu 16 juta; butuh memori besar. 3\) 57 orang.
