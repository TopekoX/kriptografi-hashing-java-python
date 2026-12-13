# Implementasi Java

JDK menyediakan semua mode ini.

## Memilih mode

```java
--8<-- "java/ModeOperasi.java:mode"
```

## Mengubah ciphertext

```java
--8<-- "java/ModeOperasi.java:ubah"
```

## Menjalankan

```java
--8<-- "java/ModeOperasi.java:utama"
```

```bash
java ModeOperasi.java
```

```text
CFB: 52679d0bea7b95a309a982b25e79d31a
OFB: 52679d0bea7b95a309a982b25e79d31a
CTR: 52679d0bea7b95a309a982b25e79d31a
CBC: c6f900b9413340c38f989453d398cfb5
CTR dibuka: KIRIM UANG 100 RIBU KE REKENING BUDI
Mengubah ciphertext:
  CTR     : KIRIM UANG 999 RIBU KE REKENING BUDI
  CBC (IV): KIRIM UANG 999 RIBU KE REKENING BUDI
```

## Latihan

1. Ubah satu byte di tengah ciphertext CFB. Blok mana saja yang terpengaruh?
2. Enkripsi dua pesan dengan CTR memakai IV yang sama, lalu XOR kedua ciphertext.

??? tip "Petunjuk"
    1\) Byte pada posisi yang sama di blok itu, dan isi satu blok sesudahnya menjadi kacau. Blok lain tetap utuh. 2\) Hasilnya sama dengan XOR kedua plaintext.
