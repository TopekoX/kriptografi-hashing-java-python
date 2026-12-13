# Implementasi Java

## Daun dan simpul

```java
--8<-- "java/PohonMerkle.java:hash"
```

## Membangun pohon

```java
--8<-- "java/PohonMerkle.java:pohon"
```

## Bukti keanggotaan

```java
--8<-- "java/PohonMerkle.java:bukti"
```

## Menjalankan

```java
--8<-- "java/PohonMerkle.java:utama"
```

```bash
java PohonMerkle.java
```

```text
Tingkat 0 : 4546c3 2fc0a1 e8059f 713486 f71435
Tingkat 1 : ebcd12 5d58b7 f71435
Tingkat 2 : cfe50b f71435
Tingkat 3 : cabdcc
Panjang bukti : 3
Data asli     : true
Data diubah   : false
Sejuta data, panjang bukti: 20
```

## Latihan

1. Tambah data keenam. Hash mana saja yang berubah?
2. Buat bukti untuk data kelima. Berapa panjangnya?

??? tip "Petunjuk"
    1\) Daun baru, induknya, dan akar. 2\) Satu, karena dua kali naik tanpa pasangan.
