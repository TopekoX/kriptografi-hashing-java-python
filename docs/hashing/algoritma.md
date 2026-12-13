# MD5, SHA-1, SHA-2, SHA-3

| Algoritma | Panjang digest | Status |
|---|---|---|
| MD5 (Rivest, 1991) | 128 bit | **Rusak**: tabrakan bisa dibuat dalam hitungan detik |
| SHA-1 | 160 bit | **Rusak**: tabrakan nyata diumumkan pada 2017 |
| SHA-256 (keluarga SHA-2) | 256 bit | Aman; pilihan umum |
| SHA-512 (keluarga SHA-2) | 512 bit | Aman |
| SHA3-256 (keluarga SHA-3) | 256 bit | Aman; rancangannya berbeda dari SHA-2 |

MD5 dan SHA-1 rusak bukan sekadar karena pendek, tetapi karena ada kelemahan rancangan yang membuat tabrakan jauh lebih mudah daripada $2^{d/2}$. Jangan dipakai untuk keamanan. MD5 masih sering dipakai untuk memeriksa kerusakan berkas yang tidak disengaja.

!!! danger "Jangan simpan kata sandi dengan hash biasa"
    SHA-256 sangat cepat, sehingga penyerang bisa mencoba miliaran tebakan. Untuk kata sandi pakai **Argon2**, **bcrypt**, **scrypt**, atau **PBKDF2**, dengan *salt* yang berbeda untuk tiap pengguna.

Berikutnya: [Kuis](kuis.md).
