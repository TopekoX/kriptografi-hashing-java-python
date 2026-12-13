# Java: Pemecah Otomatis

```java
--8<-- "java/PecahkanOtomatis.java:pecahkan"
```

`DetektorBahasa` dibuat **di luar** perulangan, sehingga kamus tidak dibaca ulang 27 kali.

```java
--8<-- "java/PecahkanOtomatis.java:utama"
```

```bash
javac CaesarCipher.java PemrosesFile.java DetektorBahasa.java PecahkanOtomatis.java
java PecahkanOtomatis
```

```text
Kunci 11: SERANG BENTENG SAAT FAJAR
```

## Latihan

1. Enkripsi kalimat Anda sendiri, lalu pecahkan. Jika tidak ada hasil, kata apa yang perlu ditambahkan ke kamus?
2. Ganti ambang menjadi 10% dan 100%. Apa yang terjadi?
3. Ubah program agar mencetak **satu** kunci dengan persentase tertinggi, tanpa memakai ambang.

??? tip "Petunjuk latihan 3"
    Simpan persentase tertinggi dan kuncinya selama perulangan, lalu cetak setelah perulangan selesai.

Berikutnya: [Pendekatan Machine Learning](machine-learning.md).
