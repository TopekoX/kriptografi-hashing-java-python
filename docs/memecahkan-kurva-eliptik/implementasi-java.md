# Implementasi Java

Program memakai [`Ecc.java`](../kurva-eliptik/java-titik.md). Jalankan dari folder `examples/java`.

## Baby-step giant-step pada kurva

```java
--8<-- "java/EccPecahkan.java:bsgs"
```

## Menghitung kunci privat dari k

```java
--8<-- "java/EccPecahkan.java:privat"
```

## k terulang

```java
--8<-- "java/EccPecahkan.java:ulang"
```

## k bisa ditebak

```java
--8<-- "java/EccPecahkan.java:tebak"
```

## Menjalankan tiga serangan

```java
--8<-- "java/EccPecahkan.java:utama"
```

```bash
javac -d out Ecc.java EccPecahkan.java
java -cp out EccPecahkan
```

```text
1. Kunci privat terlalu kecil
   20 bit: 1805 langkah, ketemu: true
   24 bit: 7172 langkah, ketemu: true
   28 bit: 28673 langkah, ketemu: true
   32 bit: 114689 langkah, ketemu: true
2. Nilai k dipakai dua kali
   Kunci privat bocor: true
3. Nilai k bisa ditebak
   k = 7777, kunci privat bocor: true
```

??? example "Kode lengkap"
    ```java title="EccPecahkan.java"
    --8<-- "java/EccPecahkan.java"
    ```

## Latihan

1. Tambahkan ukuran 40 bit pada serangan 1. Berapa kali lebih lama daripada 32 bit?
2. Pada serangan 3, ubah `k` menjadi 200000 tanpa mengubah batas. Apa yang terjadi?
3. Ubah serangan 2 agar memakai dua `k` berbeda. Apa hasilnya?

??? tip "Petunjuk"
    1\) Sekitar 16 kali. 2\) Pencarian gagal. Python berhenti dengan galat karena hasilnya `None`; Java mendapat `-1` lalu mencetak `false`. 3\) Galat "k berbeda".
