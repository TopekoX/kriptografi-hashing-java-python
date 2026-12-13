# Di Mana Kelemahannya?

!!! tip "Bahasa sederhananya"
    AES kuat, tetapi aplikasi yang memakainya bisa lemah. Gembok baja tidak berguna jika kuncinya ditaruh di bawah keset.

Penyerang jarang melawan matematika AES. Yang diserang adalah **cara pemakaiannya**.

| Kesalahan | Akibat | Pencegahan |
|---|---|---|
| Kunci dari kata sandi lemah | Kata sandi ditebak, bukan kuncinya | Kata sandi panjang dan [PBKDF2](../aes/java-gcm.md) atau Argon2 |
| Kunci ditulis di kode sumber | Terbaca siapa pun yang punya programnya | Simpan di pengelola rahasia |
| Kunci dari `Random` | Seed bisa ditebak | `SecureRandom` atau `secrets` |
| Mode ECB | Pola data bocor | Gunakan GCM |
| IV diulang pada GCM | Kerahasiaan dan autentikasi rusak | IV baru tiap pesan |
| Tanpa autentikasi | Ciphertext bisa diubah diam-diam | Gunakan GCM |
| Implementasi sendiri | Kunci bocor lewat waktu eksekusi (*side channel*) | Pustaka terpercaya |

Ringkasnya: pakai **pustaka terpercaya**, **mode terautentikasi**, dan **kunci acak yang dijaga**.

## Penjelasan

**Contoh untuk tiap kesalahan utama:**

| Kesalahan | Contoh nyata di kode |
|---|---|
| Kunci ditulis di kode | `kunci = "rahasia123456789"` lalu diunggah ke GitHub |
| Kunci dari pengacak biasa | `random.randbytes(16)` atau `new Random()` |
| Mode ECB | `Cipher.getInstance("AES")` di Java |
| Tanpa autentikasi | Memakai CBC lalu langsung mempercayai hasilnya |

**Side channel** artinya informasi bocor lewat jalan samping: lama waktu proses, pemakaian daya, atau pesan galat, bukan lewat ciphertext-nya.

Pedoman praktis untuk pemula: pakai AES-GCM dari pustaka resmi, buat kunci dengan `SecureRandom` atau `secrets`, dan jangan menulis AES sendiri di aplikasi nyata.

Berikutnya: [Kuis](kuis.md).
