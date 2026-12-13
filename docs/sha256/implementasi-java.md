# Implementasi Java

## Konstanta

```java
--8<-- "java/Sha256Manual.java:konstanta"
```

## Padding

```java
--8<-- "java/Sha256Manual.java:padding"
```

## Fungsi kompresi

```java
--8<-- "java/Sha256Manual.java:kompresi"
```

## Menggabungkan

```java
--8<-- "java/Sha256Manual.java:hash"
```

## Melanjutkan hash

```java
--8<-- "java/Sha256Manual.java:perpanjang"
```

## Menjalankan

```java
--8<-- "java/Sha256Manual.java:utama"
```

```bash
java Sha256Manual.java
```

```text
K[0] = 428a2f98  H0[0] = 6a09e667
SHA-256(abc) = ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad
Cocok dengan pustaka (0-199 byte): true
Tag baru diterima server: true
```

Untuk aplikasi nyata tetap pakai `MessageDigest`.

## Latihan

1. Berapa blok untuk pesan 119 byte? Bagaimana dengan 120 byte?
2. Kurangi ronde menjadi 8. Apakah hasilnya masih sama dengan pustaka?

??? tip "Petunjuk"
    1\) Dua blok; tiga blok. 2\) Tidak; hasilnya sama sekali berbeda.
