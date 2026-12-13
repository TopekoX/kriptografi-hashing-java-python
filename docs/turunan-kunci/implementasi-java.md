# Implementasi Java

## PBKDF2

```java
--8<-- "java/TurunanKunci.java:pbkdf2"
```

## HKDF

```java
--8<-- "java/TurunanKunci.java:hkdf"
```

## Menjalankan

```java
--8<-- "java/TurunanKunci.java:utama"
```

```bash
java TurunanKunci.java
```

```text
PBKDF2 : ea40f2955e52dbb849263d72d670e0e65702b3ad5f08089e25507501dcabce60
Cocok pustaka: true
HKDF   : 3cb25f25faacd57a90434f64d0362f2a2d2d0a90cf1a5a4c5db02d56ecc4c5bf34007208d5b887185865
Kunci enkripsi: cf4e9d9fd3b3a66d15aba14a6317ebe9
Kunci MAC     : 79b1bf8a2ea16fcaefdf14c0607103ab
Sama          : false
```

scrypt tidak tersedia di JDK, sehingga hanya ada di versi Python.

## Latihan

1. Naikkan putaran PBKDF2 menjadi 600.000. Bagaimana waktunya?
2. Minta HKDF menghasilkan 64 byte. Berapa kali HMAC dipanggil pada tahap kembangkan?

??? tip "Petunjuk"
    1\) Sekitar enam kali lebih lama daripada 100.000. 2\) Dua kali.
