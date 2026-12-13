# Implementasi Java

Program ini memakai `VigenereCipher`, `DetektorBahasa`, dan `PemrosesFile` dari bab sebelumnya.

## 1. Mencari jarak pengulangan

```java
--8<-- "java/Kasiski.java:jarak"
```

## 2. Menebak panjang kunci

```java
--8<-- "java/Kasiski.java:panjang"
```

## 3. Membuat profil bahasa

Profil dipelajari dari `data/teks_acuan.txt`, teks yang **berbeda** dari pesan yang diserang.

```java
--8<-- "java/Kasiski.java:profil"
```

## 4. Mencari kandidat huruf kunci

```java
--8<-- "java/Kasiski.java:subkunci"
```

## 5. Menyusun kombinasi

Java tidak punya fungsi seperti `product`, jadi kombinasinya disusun posisi demi posisi.

```java
--8<-- "java/Kasiski.java:kombinasi"
```

## 6. Menggabungkan semuanya

```java
--8<-- "java/Kasiski.java:pecahkan"
```

## 7. Menguji

```java
--8<-- "java/Kasiski.java:utama"
```

Jalankan dari folder `examples/java`:

```bash
javac VigenereCipher.java PemrosesFile.java DetektorBahasa.java Kasiski.java
java Kasiski
```

```text
Perkiraan panjang kunci: 5
Kandidat huruf ke-1: K T
Kandidat huruf ke-2: U A
Kandidat huruf ke-3: N G
Kandidat huruf ke-4: C W
Kandidat huruf ke-5: I B
Kombinasi yang dicoba: 32
Kunci ditemukan: KUNCI
KEAMANAN DATA ADALAH HAL YANG SANGAT PENTING DALAM DUNIA DIGITAL
```

??? example "Kasiski.java"
    ```java
    --8<-- "java/Kasiski.java"
    ```

## Latihan

1. Ganti kunci menjadi `MEJA`, lalu `RAHASIA`. Apakah tetap ditemukan?
2. Perpendek pesan sedikit demi sedikit. Pada panjang berapa serangan mulai gagal?
3. Ganti teks acuan dengan teks bahasa Inggris. Apa pengaruhnya pada kandidat huruf?

??? tip "Petunjuk latihan 2"
    Gunakan potongan awal pesan dan bandingkan kunci yang ditemukan dengan kunci asli.
