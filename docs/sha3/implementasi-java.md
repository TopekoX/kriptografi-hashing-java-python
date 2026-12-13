# Implementasi Java

## Permutasi Keccak

```java
--8<-- "java/Sha3Manual.java:permutasi"
```

## Menyerap dan memeras

```java
--8<-- "java/Sha3Manual.java:spons"
```

## Menjalankan

```java
--8<-- "java/Sha3Manual.java:utama"
```

```bash
java Sha3Manual.java
```

```text
SHA3-256(abc) = 3a985da74fe225b2045c172d6bd390bd855f086e3e9d525b46bfe24511431532
Cocok dengan pustaka (0-299 byte): true
Bit berbeda Halo/halo: 131 dari 256
```

Untuk aplikasi nyata pakai `MessageDigest.getInstance("SHA3-256")`.

## Latihan

1. Ganti byte padding `06` menjadi `01`. Apa yang terjadi pada hasilnya?
2. Ubah jumlah ronde menjadi 1, lalu hitung bit berbeda antara `Halo` dan `halo`.

??? tip "Petunjuk"
    1\) Berubah total; itulah varian Keccak-256. 2\) Jauh lebih sedikit daripada separuh, tanda pengadukan belum cukup.
