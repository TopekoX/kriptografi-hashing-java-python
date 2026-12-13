# Implementasi Java

Jalankan dari folder `examples/java`.

## 1. Memecahkan parameter kecil

```java
--8<-- "java/DhPecahkan.java:serang"
--8<-- "java/DhPecahkan.java:utama"
```

```bash
javac -d out LogaritmaDiskret.java DhPecahkan.java
java -cp out DhPecahkan
```

```text
Yang disadap          : A = 8242351 B = 3534073
Rahasia Alice ditemukan: 3141592
Kunci menurut penyadap : 3809571
Kunci asli             : 3809571
```

## 2. Simulasi man in the middle

```java
--8<-- "java/DhMitm.java:serang"
```

## 3. Menguji pencegahan

```java
--8<-- "java/DhMitm.java:cek"
```

```bash
java DhMitm.java
```

```text
Alice & Mallory berbagi kunci: true
Bob & Mallory berbagi kunci  : true
Mallory membaca : Transfer 100 ke Bob
Bob menerima    : Transfer 900 ke Mallory

Hash   -> nilai palsu diterima: true
HMAC   -> nilai palsu diterima: false
```

## 4. Mencegah dengan tanda tangan digital

```java
--8<-- "java/DhTandaTangan.java:tanda"
--8<-- "java/DhTandaTangan.java:utama"
```

```bash
java DhTandaTangan.java
```

```text
Dari Alice           : true
Diganti Mallory      : false
Ditandatangani sendiri: false
```

Hanya nilai yang benar-benar ditandatangani Alice yang diterima. Dalam protokol nyata, data yang ditandatangani juga mencakup identitas dan nilai unik sesi, agar tanda tangan lama tidak bisa dipakai ulang.

??? example "Kode lengkap"
    ```java title="DhPecahkan.java"
    --8<-- "java/DhPecahkan.java"
    ```

    ```java title="DhMitm.java"
    --8<-- "java/DhMitm.java"
    ```

    ```java title="DhTandaTangan.java"
    --8<-- "java/DhTandaTangan.java"
    ```

## Latihan

1. Perbesar `p` pada `DhPecahkan` menjadi 1000000007 dengan `g = 5`. Bagaimana waktu jalannya?
2. Pada simulasi, ubah Mallory agar hanya **membaca** tanpa mengubah. Apakah Bob bisa menyadarinya?
3. Ubah satu byte `publikDhAlice` setelah ditandatangani. Apa hasil pemeriksaannya?

??? tip "Petunjuk"
    1\) Masih cepat: baby-step giant-step hanya butuh sekitar 32 ribu langkah per sisi. 2\) Tidak. 3\) `false`.
