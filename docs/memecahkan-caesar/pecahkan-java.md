# Memecahkan Cipher di Java

Sekarang penghitung frekuensi dipakai untuk menebak kunci.

## Menebak kunci

```java
--8<-- "java/PecahkanCaesar.java:tebak"
```

Nilai terbesar dicari dengan **pencarian linear**. Syarat `teratas == null` penting untuk putaran pertama; tanpanya terjadi `NullPointerException`. `Math.floorMod` menangani selisih negatif.

## Menguji

```java
--8<-- "java/PecahkanCaesar.java:utama"
```

```bash
javac CaesarCipher.java AnalisisFrekuensi.java PecahkanCaesar.java
java PecahkanCaesar
```

```text
Asumsi spasi, kunci: 9
Asumsi A, kunci    : 8
KRIPTOGRAFI ADALAH ILMU UNTUK MENJAGA KERAHASIAAN
Teks pendek, kunci : 6
```

Hasilnya sama dengan [versi Python](pecahkan-python.md). Semakin panjang ciphertext, semakin dapat diandalkan tebakannya.

## Latihan

1. Ubah program agar menampilkan hasil dekripsi untuk **tiga** karakter teratas, masing-masing dengan asumsi A.
2. Enkripsi satu paragraf bahasa Inggris, lalu bandingkan asumsi spasi, E, dan A.
3. Gabungkan kedua teknik: urutkan hasil brute force berdasarkan banyaknya kata umum seperti `YANG`, `DAN`, `DI`.

Berikutnya: [Kuis Analisis Frekuensi](kuis-frekuensi.md).
