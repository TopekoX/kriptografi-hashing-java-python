# Implementasi Java

Jalankan dari folder `examples/java`.

## 1. Brute force skala kecil

```java
--8<-- "java/PecahkanDes.java:cari"
```

```java
--8<-- "java/PecahkanDes.java:utama"
```

```bash
java PecahkanDes.java
```

```text
Kunci ditemukan : KUNCI-XZ
Percobaan       : 5678
Sama dengan asli: true
Laju            : 80101 kunci/detik
Seluruh 2^56    : 28526 tahun
```

Java memakai DES bawaan, sehingga jauh lebih cepat daripada DES Python tulisan kita. Tetap saja, ribuan tahun untuk satu komputer.

## 2. Mengukur ketidaklinearan S-box

```java
--8<-- "java/AnalisisSbox.java:sbox"
--8<-- "java/AnalisisSbox.java:linear"
--8<-- "java/AnalisisSbox.java:diferensial"
--8<-- "java/AnalisisSbox.java:utama"
```

```bash
java AnalisisSbox.java
```

```text
Linear S5     : 12 dari 64
Selisih S1    : [0, 8, 16, 6, 2, 0, 0, 12, 6, 0, 0, 0, 0, 8, 0, 6]
Paling sering : 2 sebanyak 16
```

??? example "Kode lengkap"
    ```java title="PecahkanDes.java"
    --8<-- "java/PecahkanDes.java"
    ```

    ```java title="AnalisisSbox.java"
    --8<-- "java/AnalisisSbox.java"
    ```

## Latihan

1. Ganti kunci rahasia menjadi `KUNCI-YZ`. Apakah kunci yang ditemukan sama persis? Mengapa?
2. Perluas pencarian menjadi 3 byte (21 bit). Berapa kali lebih lama?
3. Cari selisih masukan lain pada S1 yang paling timpang.

??? tip "Petunjuk"
    1\) Ditemukan `KUNCI-XZ`: `X` dan `Y` hanya berbeda pada bit parity. 2\) Paling lama 128 kali. 3\) Coba semua nilai 1 sampai 63 dalam perulangan.
