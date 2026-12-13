# Mode Operasi dan Padding

!!! tip "Bahasa sederhananya"
    DES hanya muat 8 byte. Halaman ini menjawab dua hal praktis: bagaimana jika pesannya **panjang**, dan bagaimana jika **tidak pas** kelipatan 8.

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

## Penjelasan

**Padding, contoh.** Pesan `HALO` panjangnya 4 byte, kurang 4. Maka ditambahkan empat byte bernilai 4:

```text
48 41 4C 4F 04 04 04 04
 H  A  L  O  └─ tambahan ─┘
```

Penerima melihat byte terakhir bernilai 4, lalu membuang 4 byte.

**ECB dan CBC, analoginya:** ECB seperti menyalin tiap kalimat dengan kamus yang sama, sehingga kalimat kembar tetap terlihat kembar. CBC mencampurkan hasil kalimat sebelumnya ke kalimat berikutnya, sehingga kalimat kembar pun hasilnya berbeda. Penjelasan lebih lengkap ada di [Mode Operasi](../mode-operasi/index.md).

Berikutnya: [Kuis](kuis.md).
