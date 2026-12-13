# Length Extension

!!! tip "Bahasa sederhananya"
    Jika stempel dibuat dengan cara yang salah, orang lain bisa **menambahkan teks** di belakang pesan dan tetap mendapat stempel sah.

Server memeriksa keaslian dengan `tag = SHA256(kunci + pesan)`. Penyerang melihat `pesan` dan `tag`, serta menebak panjang kunci.

## Langkah

1. Muat `tag` sebagai keadaan SHA-256.
2. Lanjutkan hashing dengan data tambahan.
3. Kirim `pesan + padding lama + tambahan` beserta tag baru.

```text
jumlah=100 ␀ padding ␀ &jumlah=999
```

Server menghitung `SHA256(kunci + seluruhnya)` dan hasilnya **cocok**.

## Siapa terdampak?

| Fungsi | Terdampak |
|---|---|
| MD5, SHA-1, SHA-256, SHA-512 | Ya |
| SHA-384, SHA-512/256 | Tidak (keluaran dipotong) |
| SHA-3 | Tidak |
| [HMAC](../autentikasi-pesan/hmac.md) dengan hash apa pun | Tidak |

Obatnya: gunakan **HMAC**.

## Penjelasan

**Cerita:** server menerima `jumlah=100` beserta tag. Penyerang tidak tahu kunci server, tetapi tag itu adalah "posisi terakhir mesin hash". Ia melanjutkan dari posisi itu dengan `&jumlah=999`.

**Mengapa ada padding di tengah?** Mesin asli sudah menambahkan padding sebelum mengeluarkan tag, sehingga penyerang harus menyertakannya agar hitungan server sama.

**Obatnya** HMAC, yang membungkus hasil dengan lapisan hash kedua.

Berikutnya: [Tabrakan di Dunia Nyata](tabrakan.md).
