# Implementasi Java

## Brute force

```java
--8<-- "java/SeranganHash.java:brute"
```

## Kamus

```java
--8<-- "java/SeranganHash.java:kamus"
```

## Tabel pelangi

```java
--8<-- "java/SeranganHash.java:pelangi"
```

## Menjalankan

```java
--8<-- "java/SeranganHash.java:utama"
```

```bash
java SeranganHash.java
```

```text
Brute force : kopi, percobaan ke-185623
Kamus       : Rahasia
Dengan salt : null
Salt bocor  : Rahasia
Rantai      : 600 rantai, ujung berbeda: 253
Tabel       : 0042 -> 0042
Tabel       : 1234 -> 1234
Tabel       : 8080 -> 8080
Cakupan     : 167 dari 200 contoh
```

Serangan *length extension* ada di [`Sha256Manual.java`](../sha256/implementasi-java.md):

```java
--8<-- "java/Sha256Manual.java:serang"
```

## Latihan

1. Ukur waktu brute force 4 huruf, lalu perkirakan untuk 6 huruf.
2. Tambah jumlah rantai menjadi 2000. Bagaimana cakupannya?

??? tip "Petunjuk"
    1\) Sekitar 676 kali lebih lama. 2\) Naik, tetapi tidak sebanding karena banyak rantai menyatu.
