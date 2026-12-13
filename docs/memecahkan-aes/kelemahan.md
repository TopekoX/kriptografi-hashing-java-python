# Di Mana Kelemahannya?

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

Berikutnya: [Kuis](kuis.md).
