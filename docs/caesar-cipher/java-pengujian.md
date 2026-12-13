# Java: Pengujian

## Menjalankan program

```java
--8<-- "java/CaesarCipher.java:utama"
```

```bash
java CaesarCipher.java
```

```text
Plaintext : Belajar kriptografi itu seru!
Ciphertext: EHODMDUCNULSWRJUDILCLWXCVHUX!
Dekripsi  : BELAJAR KRIPTOGRAFI ITU SERU!
```

Keluarannya sama persis dengan [versi Python](python-pengujian.md), sehingga pesan yang dienkripsi di satu bahasa bisa didekripsi di bahasa lain.

Kunci untuk enkripsi dan dekripsi harus sama. Coba ganti salah satunya dan lihat hasilnya.

## Kode lengkap

??? example "CaesarCipher.java"
    ```java
    --8<-- "java/CaesarCipher.java"
    ```

## Latihan

1. Ubah program agar membaca pesan dan kunci dari pengguna (`input()` di Python, `Scanner` di Java).
2. Tambahkan angka 0–9 ke alfabet. Berapa ukuran alfabetnya sekarang?
3. Ciphertext `MPWLULBKNLPCLB` dibuat dengan alfabet 27 karakter. Cetak hasil dekripsinya untuk semua kunci 1–26, lalu temukan yang terbaca.

??? tip "Petunjuk"
    1. Ubah masukan kunci dari teks menjadi bilangan bulat.
    2. Ukurannya menjadi 37.
    3. Gunakan perulangan dan panggil method `dekripsi`.
