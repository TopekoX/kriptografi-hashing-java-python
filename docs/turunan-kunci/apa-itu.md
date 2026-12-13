# Apa itu KDF?

!!! tip "Bahasa sederhananya"
    KDF mengubah "bahan mentah" seperti kata sandi menjadi **kunci yang layak** dipakai enkripsi.

AES meminta kunci 16 atau 32 byte yang tampak acak. Yang tersedia sering kali bukan itu:

| Bahan | Masalahnya |
|---|---|
| Kata sandi `kucingku7` | Pendek dan mudah ditebak |
| Hasil [Diffie-Hellman](../diffie-hellman/index.md) | Bilangan besar, tidak seragam |
| Satu kunci induk | Dibutuhkan beberapa kunci terpisah |

**KDF** menjawab ketiganya.

## Dua keluarga

| Keluarga | Untuk bahan | Sifat penting | Contoh |
|---|---|---|---|
| **Berbasis kata sandi** | Lemah, bisa ditebak | Sengaja **lambat** | PBKDF2, scrypt, Argon2 |
| **Berbasis kunci** | Sudah kuat | Cepat, memisahkan kegunaan | HKDF |

!!! danger
    Jangan tertukar. HKDF terlalu cepat untuk kata sandi.

## Mengapa lambat itu baik?

Pengguna sah menebak **sekali**: tambahan 0,1 detik tidak terasa. Penyerang menebak **miliaran** kali: tiap tambahan waktu dikalikan miliaran.

## Penjelasan

**Analogi dapur:** kata sandi adalah bahan mentah, KDF adalah proses memasak, kunci adalah hidangan jadi.

**Dua keluarga, kapan dipakai:**

| Bahan Anda | Contoh | Pilih |
|---|---|---|
| Diketik manusia | `kucingku7` | Yang lambat |
| Sudah acak panjang | Hasil Diffie-Hellman | HKDF |

"Lambat" di sini sekitar sepersekian detik, cukup untuk menyulitkan penebak massal tanpa mengganggu pengguna.

Berikutnya: [PBKDF2](pbkdf2.md).
