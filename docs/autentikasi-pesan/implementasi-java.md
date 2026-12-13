# Implementasi Java

## Membuat dan memeriksa tag

```java
--8<-- "java/AutentikasiPesan.java:periksa"
```

## HMAC dari definisinya

```java
--8<-- "java/AutentikasiPesan.java:manual"
```

## Menjalankan

```java
--8<-- "java/AutentikasiPesan.java:utama"
```

```bash
java AutentikasiPesan.java
```

```text
Tag          : 23541c0c0873f19ffa74c5f4fddb0fde1b4fdd00825b2f196ac1e174f1a5b044
Cara manual  : true
Pesan asli   : true
Pesan diubah : false
Kunci salah  : false
```

## Latihan

1. Ubah satu byte terakhir pada tag. Apa hasil pemeriksaannya?
2. Gabungkan `mode_operasi.py` (CTR) dan `mac.py` menjadi *encrypt-then-MAC*.

??? tip "Petunjuk"
    1\) Ditolak. 2\) Lihat [enkripsi hibrida](../rsa/python-hibrida.md) yang memakai pola yang sama.
