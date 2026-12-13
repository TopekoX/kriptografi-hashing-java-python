# Java: Detektor Bahasa

## Menyiapkan kamus

```java
--8<-- "java/DetektorBahasa.java:siapkan"
```

## Menghitung kata yang dikenal

```java
--8<-- "java/DetektorBahasa.java:hitung"
```

`split("[^A-Z]+")` memecah teks pada semua yang bukan huruf. Potongan kosong disaring, karena muncul jika teks diawali tanda baca.

## Klasifikasi

```java
--8<-- "java/DetektorBahasa.java:klasifikasi"
```

!!! warning "Pembagian bilangan bulat"
    `5 / 6` di Java bernilai `0`. Mengalikan dengan `100.0` lebih dulu membuat hasilnya bilangan pecahan.

## Menguji

```java
--8<-- "java/DetektorBahasa.java:utama"
```

```bash
javac PemrosesFile.java DetektorBahasa.java
java DetektorBahasa
```

```text
 83.3%  true   Saya sedang belajar kriptografi di rumah.
 85.7%  true   Pesan rahasia itu harus dijaga dengan kunci.
  0.0%  false  The quick brown fox jumps over the lazy dog.
  0.0%  false  XQZ PLMK WRTV
```

Berikutnya: [Pemecah Otomatis](java-pecahkan.md).
