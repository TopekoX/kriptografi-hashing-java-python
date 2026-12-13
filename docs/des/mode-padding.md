# Mode Operasi dan Padding

DES hanya mengolah **satu blok 8 byte**. Untuk pesan panjang dibutuhkan *mode operasi*.

## ECB (Electronic Codebook)

Setiap blok dienkripsi sendiri-sendiri:

$$
C_i = E_K(P_i)
$$

Blok plaintext yang sama menghasilkan blok ciphertext yang **sama**, sehingga pola data bocor. Jangan dipakai.

## CBC (Cipher Block Chaining)

Setiap blok di-XOR dulu dengan ciphertext sebelumnya:

$$
C_i = E_K(P_i \oplus C_{i-1}), \qquad C_0 = IV
$$

**IV** (*initialization vector*) adalah 8 byte acak yang baru untuk setiap pesan. IV tidak perlu dirahasiakan, tetapi penerima membutuhkannya, jadi biasanya ditempel di depan ciphertext.

!!! note
    CBC menyembunyikan pola, tetapi tidak mendeteksi ciphertext yang diubah orang. Untuk itu dipakai mode terautentikasi seperti GCM pada AES.

## Padding PKCS#5

Jika panjang pesan bukan kelipatan 8, tambahkan $n$ byte yang masing-masing **bernilai $n$**:

| Sisa ruang | Byte tambahan |
|---:|---|
| 1 | `01` |
| 3 | `03 03 03` |
| 8 (pesan sudah pas) | `08 08 08 08 08 08 08 08` |

Padding **selalu** ditambahkan, supaya penerima pasti tahu berapa byte yang harus dibuang.

Berikutnya: [Kuis](kuis.md).
