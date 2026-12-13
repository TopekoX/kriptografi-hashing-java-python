# Implementasi Java

## Substitusi

```java
--8<-- "java/SubstitusiTransposisi.java:substitusi"
```

## Transposisi

```java
--8<-- "java/SubstitusiTransposisi.java:transposisi"
```

## Menjalankan

```java
--8<-- "java/SubstitusiTransposisi.java:utama"
```

```bash
java SubstitusiTransposisi.java
```

```text
Alfabet asal : ABCDEFGHIJKLMNOPQRSTUVWXYZ
Alfabet sandi: RAHSIBCDEFGJKLMNOPQTUVWXYZ
Substitusi   : QIPRLC AILTILC QRRT BRFRP
Dibuka       : SERANG BENTENG SAAT FAJAR
Transposisi  : AEGTANN  RSGTSFRBNAJE EAA
Dibuka       : SERANG BENTENG SAAT FAJAR
Huruf sama   : true
Kunci substitusi: 26! = 403291461126605635584000000
```

## Latihan

1. Enkripsi pesan dengan substitusi, lalu transposisi. Apakah frekuensi hurufnya masih terlihat?
2. Buat kunci substitusi acak penuh dengan `SecureRandom`.

??? tip "Petunjuk"
    1\) Ya, transposisi tidak mengubah frekuensi. 2\) Acak daftar 26 huruf dengan `Collections.shuffle(daftar, new SecureRandom())`.
