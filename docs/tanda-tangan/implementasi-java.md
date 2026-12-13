# Implementasi Java

## Pemalsuan RSA polos

```java
--8<-- "java/TandaTangan.java:polos"
```

## RSA-PSS

```java
--8<-- "java/TandaTangan.java:pss"
```

## Ed25519

```java
--8<-- "java/TandaTangan.java:ed25519"
```

## Menjalankan

```java
--8<-- "java/TandaTangan.java:utama"
```

```bash
java TandaTangan.java
```

```text
Tanda tangan 5 dan 7     : 1044 717
Palsu untuk 35 diterima  : true
Pasangan karangan        : 1793 1234 true
Panjang tanda tangan     : 256 byte
Pesan asli               : true
Pesan diubah             : false
Kunci publik lain        : false
Tanda tangan dua kali sama: false
Ed25519                  : 64 byte, true
```

## Latihan

1. Ubah satu byte tanda tangan. Apa hasil verifikasinya?
2. Dengan `n = 2773`, buat tanda tangan palsu untuk 25 hanya dari tanda tangan 5.

??? tip "Petunjuk"
    1\) `false`. 2\) Kalikan tanda tangan 5 dengan dirinya sendiri, lalu ambil modulo `n`.
