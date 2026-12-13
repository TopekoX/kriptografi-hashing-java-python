# Operasi XOR

Bentuk asli OTP bekerja pada **bit** dengan operasi **XOR** (*exclusive or*, lambang $\oplus$).

| $x$ | $y$ | $x \oplus y$ |
|---:|---:|---:|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

Hasilnya 1 hanya jika kedua bit **berbeda**.

## Dari huruf ke biner

Setiap karakter ASCII punya nomor yang bisa ditulis dalam 8 bit. Huruf `a` bernomor 97:

$$
97 = 64 + 32 + 1 = 01100001_2
$$

## Mengapa XOR disukai?

**Kebalikannya adalah dirinya sendiri** (disebut *involusi*):

$$
(P \oplus K) \oplus K = P
$$

Satu fungsi cukup untuk enkripsi **dan** dekripsi. XOR juga dipakai luas di DES dan AES.

Selain itu, jika bit kunci acak (0 atau 1 sama besar peluangnya), bit hasilnya juga acak sama rata, apa pun bit pesannya.

XOR mirip penjumlahan **tanpa simpanan** (*carry*). Jika tidak ada simpanan, hasilnya sama: $16 \oplus 10 = 26 = 16 + 10$.

## Kode

=== "Java"

    ```java
    --8<-- "java/OtpXor.java:xor"
    --8<-- "java/OtpXor.java:utama"
    ```

=== "Python"

    ```python
    --8<-- "python/otp_xor.py:xor"
    --8<-- "python/otp_xor.py:utama"
    ```

Contoh keluaran (kunci acak, jadi baris kunci dan sandi selalu berbeda):

```text
Pesan   : 01001000 01000001 01001100 01001111
Kunci   : 11000011 00100111 01110100 10110010
Sandi   : 10001011 01100110 00111000 11111101
Dekripsi: 01001000 01000001 01001100 01001111 = HALO
```

??? example "Kode lengkap"
    === "Java"

        ```java
        --8<-- "java/OtpXor.java"
        ```

    === "Python"

        ```python
        --8<-- "python/otp_xor.py"
        ```

Berikutnya: [Contoh Perhitungan](contoh.md).
