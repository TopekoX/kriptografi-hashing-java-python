# Java: GCM dan Kata Sandi

## Masalah CBC

CBC menyembunyikan isi, tetapi **tidak mendeteksi perubahan**. Mode **GCM** menambahkan *tag* autentikasi: ciphertext yang diubah akan ditolak. Untuk aplikasi baru, pilih GCM.

## Kunci dari kata sandi

Kata sandi tidak boleh langsung dipotong menjadi kunci, dan sekali hash SHA juga terlalu cepat ditebak. Gunakan fungsi yang sengaja **lambat**, seperti PBKDF2, dengan **salt** acak.

```java
--8<-- "java/AesGcm.java:kunci"
```

## Enkripsi dengan GCM

```java
--8<-- "java/AesGcm.java:gcm"
```

```java
--8<-- "java/AesGcm.java:utama"
```

```bash
java AesGcm.java
```

```text
Panjang pesan     : 11
Panjang ciphertext: 27 (termasuk tag 16 byte)
Dekripsi          : Bayar Rp100
Setelah diubah    : ditolak
```

GCM tidak butuh padding. Salt dan IV tidak rahasia, tetapi harus dikirim bersama ciphertext.

!!! danger "Jangan mengulang IV"
    Pada GCM, memakai IV yang sama dua kali dengan kunci yang sama merusak kerahasiaan **dan** autentikasinya.

??? example "AesGcm.java"
    ```java
    --8<-- "java/AesGcm.java"
    ```

## Latihan

1. Pada `aes.py`, ubah satu bit plaintext. Berapa bit ciphertext yang berubah?
2. Buat ronde terakhir memakai MixColumns. Apakah hasilnya masih cocok dengan Java?
3. Gabungkan salt, IV, dan ciphertext menjadi satu teks Base64, lalu buat fungsi dekripsinya.

??? tip "Petunjuk"
    1\) Sekitar separuh dari 128 bit. 2\) Tidak; hasilnya bukan AES standar. 3\) Salt 16 byte pertama, IV 12 byte berikutnya.
