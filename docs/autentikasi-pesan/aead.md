# Enkripsi Terautentikasi

!!! tip "Bahasa sederhananya"
    Sebagian besar pesan perlu **dirahasiakan sekaligus dijaga keasliannya**. AEAD melakukan keduanya dalam satu langkah.

Sebagian besar pesan perlu dirahasiakan **sekaligus** dilindungi dari perubahan.

## Urutan penggabungan

| Cara | Urutan | Penilaian |
|---|---|---|
| *Encrypt-then-MAC* | Enkripsi, lalu MAC atas ciphertext | **Dianjurkan** |
| *MAC-then-encrypt* | MAC plaintext, lalu enkripsi keduanya | Rawan salah penerapan |
| *Encrypt-and-MAC* | MAC atas plaintext dikirim terbuka | Bisa membocorkan isi |

Pada *encrypt-then-MAC*, pakai **dua kunci berbeda**, dan sertakan IV atau nonce dalam perhitungan MAC.

## AEAD

Lebih aman memakai algoritma yang sudah menggabungkan keduanya, disebut **AEAD** (*Authenticated Encryption with Associated Data*):

| Algoritma | Enkripsi | Tag |
|---|---|---|
| AES-GCM | AES-CTR | GHASH |
| ChaCha20-Poly1305 | [ChaCha20](../cipher-aliran/chacha20.md) | Poly1305 |

*Associated data* adalah bagian yang tidak dirahasiakan tetapi ikut dilindungi, misalnya alamat tujuan.

Contoh AES-GCM ada di [bab AES](../aes/java-gcm.md). Pada GCM, nonce yang terulang berakibat fatal.

## Penjelasan

**Encrypt-then-MAC, urutannya:**

1. Kunci pesannya.
2. Beri stempel pada hasil yang sudah terkunci.
3. Penerima memeriksa stempel dulu; jika palsu, langsung dibuang tanpa dibuka.

**Associated data** contohnya alamat di luar amplop: tukang pos harus bisa membacanya, tetapi tidak boleh ada yang menggantinya.

Untuk pemula: cukup pakai **AES-GCM** atau **ChaCha20-Poly1305**. Keduanya sudah mengurus urutan yang benar.

Berikutnya: [Kuis](kuis.md).
