# Java: Enkripsi

Kita membuat class `CaesarCipher` dengan dua method: `enkripsi` dan `dekripsi`.

## Konstanta

```java
--8<-- "java/CaesarCipher.java:alfabet"
```

Alfabetnya memuat 26 huruf dan spasi, total 27 karakter. Spasi berada di indeks 0, `A` di indeks 1, sampai `Z` di indeks 26.

## Method enkripsi

```java
--8<-- "java/CaesarCipher.java:enkripsi"
```

Langkahnya:

1. Plaintext diubah ke huruf besar. `Locale.ROOT` membuat hasilnya tidak bergantung pada pengaturan bahasa komputer.
2. Perulangan mengambil karakter satu per satu dengan `charAt`.
3. `indexOf` mencari indeks karakter di alfabet, atau `-1` jika tidak ada.
4. Indeks ditambah kunci lalu diambil modulo `ALFABET.length()`. Tanpa modulo, indeks bisa melewati batas.
5. Karakter baru dirangkai dengan `StringBuilder`, lebih efisien daripada menyambung `String` berulang kali.

Waktu jalannya $O(n)$, sebanding dengan panjang pesan.

Berikutnya: [Dekripsi](java-dekripsi.md).
