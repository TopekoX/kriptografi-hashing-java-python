# Python: Pengujian

Kita buktikan dua sifat OTP.

## Satu ciphertext, pesan apa pun

```python
--8<-- "python/otp_uji.py:kunci_lain"
```

## Frekuensi menjadi rata

```python
--8<-- "python/otp_uji.py:utama"
```

```bash
python3 otp_uji.py
```

```text
SERANG PAGI
MUNDUR SAJA
Paling sedikit: 929 | paling banyak: 1067
```

Ciphertext yang sama terbaca sebagai `SERANG PAGI` **maupun** `MUNDUR SAJA`. Penyerang tidak punya cara membedakannya.

Dari 27.000 huruf A, setiap karakter muncul sekitar 1.000 kali. Angkanya berbeda tiap dijalankan.

Grafik berikut memakai contoh lain, yaitu teks bahasa Indonesia sekitar 1.900 karakter:

![Frekuensi sebelum dan sesudah enkripsi one-time pad](../assets/images/otp-frekuensi.svg)

Bandingkan dengan [Caesar](../memecahkan-caesar/analisis-frekuensi.md), yang hanya menggeser grafiknya.

Berikutnya: [Membuat Kunci di Java](java-kunci.md).
