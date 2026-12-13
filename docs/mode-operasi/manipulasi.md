# Ciphertext yang Bisa Diubah

!!! tip "Bahasa sederhananya"
    Mengunci pesan **tidak** mencegah orang mengubahnya. Penyerang bisa mengubah isi tanpa pernah membacanya.

Enkripsi merahasiakan isi, tetapi **tidak** menjamin isi tidak diubah.

## Membalik bit pada CTR

Karena $c = p \oplus k$, penyerang yang menebak isi suatu posisi cukup menghitung:

$$
c' = c \oplus p_{\text{lama}} \oplus p_{\text{baru}}
$$

Saat dibuka, hasilnya menjadi $p_{\text{baru}}$. Kunci tidak diperlukan.

```text
KIRIM UANG 100 RIBU  →  KIRIM UANG 999 RIBU
```

## Pada CBC

Mengubah **IV** mengubah blok pertama plaintext dengan cara yang sama. Mengubah satu blok ciphertext merusak blok itu, tetapi mengubah blok berikutnya sesuai keinginan penyerang.

Jika server juga memberi tahu apakah padding-nya sah, penyerang bisa membuka isi pesan sedikit demi sedikit (*padding oracle*).

## Pencegahan

Pastikan keutuhan pesan **diperiksa sebelum** dibuka, dengan [MAC atau enkripsi terautentikasi](../autentikasi-pesan/index.md).

## Penjelasan

**Analogi:** amplop buram dengan isian angka yang tintanya bisa ditambah dari luar. Anda tidak perlu membuka amplop untuk mengubah `1` menjadi `9`.

**Mengapa bisa pada CTR?** Ciphertext = pesan XOR aliran kunci. Membalik sebuah bit pada ciphertext akan membalik bit yang **sama** pada pesan saat dibuka.

Penyerang hanya perlu menebak isi dan letaknya, misalnya format pesan bank yang sudah diketahui umum.

**Kesimpulan untuk pemula:** selalu pakai mode yang memeriksa keaslian, seperti AES-GCM. Penjelasannya di [Autentikasi Pesan](../autentikasi-pesan/index.md).

Berikutnya: [Kuis](kuis.md).
