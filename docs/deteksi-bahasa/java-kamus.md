# Java: Membaca Kamus

Pekerjaan membaca file dipisahkan ke class `PemrosesFile`.

```java
--8<-- "java/PemrosesFile.java:baca"
```

- `HashSet` membuat pencarian kata cepat, rata-rata $O(1)$. `ArrayList` harus diperiksa satu per satu.
- **try-with-resources** menutup `BufferedReader` otomatis, tanpa `close()` manual.
- `readLine()` mengembalikan `null` saat berkas habis, yang menghentikan perulangan.
- Kesalahan baca diteruskan sebagai `UncheckedIOException` dengan pesan yang jelas, bukan diabaikan.

!!! warning "Lokasi berkas"
    Path `../data/kata_indonesia.txt` relatif terhadap folder tempat program **dijalankan**. Jalankan dari folder `examples/java`.

??? example "PemrosesFile.java"
    ```java
    --8<-- "java/PemrosesFile.java"
    ```

Berikutnya: [Detektor Bahasa](java-detektor.md).
