# Java: Pengujian

## Satu ciphertext, pesan apa pun

```java
--8<-- "java/UjiOneTimePad.java:kunci_lain"
```

## Menguji

```java
--8<-- "java/UjiOneTimePad.java:utama"
```

```bash
javac PembangkitKunci.java OneTimePad.java UjiOneTimePad.java
java UjiOneTimePad
```

```text
SERANG PAGI
MUNDUR SAJA
Paling sedikit: 949 | paling banyak: 1077
```

## Mengapa OTP jarang dipakai?

- Kunci harus sepanjang semua data yang dikirim.
- Kunci harus dipertukarkan dengan aman lebih dulu. Jika ada saluran seaman itu, mengapa tidak mengirim pesannya sekalian?
- Kunci tidak boleh dipakai ulang, sehingga pengelolaannya berat.
- OTP tidak melindungi integritas: penyerang bisa mengubah ciphertext tanpa ketahuan.

Karena itu dalam praktik dipakai cipher berkunci pendek seperti **AES**.

## Latihan

1. Enkripsi dua pesan dengan kunci yang sama, lalu kurangkan kedua ciphertext huruf demi huruf modulo 27. Apa hubungannya dengan kedua pesan?
2. Ubah satu huruf ciphertext sebelum didekripsi. Apa yang terjadi?
3. Ganti `SecureRandom` dengan `new Random(1)`. Mengapa hasilnya selalu sama?

??? tip "Petunjuk latihan 1"
    Hasilnya sama dengan selisih kedua plaintext. Kuncinya tersingkir.
