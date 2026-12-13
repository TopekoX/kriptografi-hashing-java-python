# Tabrakan di Dunia Nyata

!!! tip "Bahasa sederhananya"
    Beberapa fungsi hash lama sudah terbukti bisa dibuat **menghasilkan sidik jari kembar**.

| Tahun | Kejadian |
|---|---|
| 2004 | Tim Wang Xiaoyun menunjukkan tabrakan MD5 |
| 2012 | Perangkat jahat **Flame** memalsukan tanda tangan kode lewat tabrakan MD5 |
| 2017 | **SHAttered**: dua PDF berbeda dengan SHA-1 sama |
| 2020 | Tabrakan SHA-1 dengan awalan pilihan sendiri |

## Mengapa tabrakan berbahaya?

Penyerang membuat dua dokumen: yang wajar dan yang jahat, dengan hash sama. Korban menandatangani yang wajar, dan [tanda tangan](../tanda-tangan/serangan.md)-nya sah pula untuk yang jahat.

## Yang harus dilakukan

| Kebutuhan | Pakai |
|---|---|
| Tanda tangan, sertifikat | SHA-256 atau lebih kuat |
| Keaslian pesan | HMAC-SHA256 |
| Kata sandi | Argon2id, scrypt, bcrypt, PBKDF2 |
| Hanya mendeteksi kerusakan tak sengaja | Apa pun, termasuk CRC |

## Penjelasan

**Contoh dampaknya:** penipu menyiapkan dua kontrak, "bayar 1 juta" dan "bayar 100 juta", yang hash-nya sama. Anda menandatangani yang pertama; tanda tangan itu ternyata cocok juga untuk yang kedua.

**SHAttered** memperlihatkan dua berkas PDF berbeda isi dengan SHA-1 yang sama persis.

**Untuk pemula:** jika melihat MD5 atau SHA-1 dipakai untuk keamanan, ganti dengan SHA-256.

Berikutnya: [Kuis](kuis.md).
