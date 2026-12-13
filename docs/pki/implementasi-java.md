# Implementasi Java

## Sertifikat dan penerbitan

```java
--8<-- "java/Sertifikat.java:sertifikat"
```

## Memeriksa rantai

```java
--8<-- "java/Sertifikat.java:periksa"
```

## Menjalankan

```java
--8<-- "java/Sertifikat.java:utama"
```

```bash
java Sertifikat.java
```

```text
Sah              : DITERIMA
Nama lain        : DITOLAK: nama tidak cocok
Tahun 2028       : DITOLAK: kedaluwarsa
Kunci ditukar    : DITOLAK: tanda tangan salah
Diterbitkan server: DITOLAK: penerbit bukan CA yang sah
Akar buatan sendiri: DITOLAK: akar tidak dipercaya
```

Ini model sederhana. Untuk X.509 sungguhan, Java menyediakan `CertificateFactory` dan `CertPathValidator`.

## Latihan

1. Periksa rantai yang sah pada tahun 2033. Sertifikat mana saja yang sudah kedaluwarsa?
2. Tambahkan daftar sertifikat yang dicabut ke fungsi pemeriksaan.

??? tip "Petunjuk"
    1\) Server (2027) dan menengah (2032). 2\) Terima sebuah `Set` berisi tanda tangan yang dicabut, lalu tolak jika ada di rantai.
