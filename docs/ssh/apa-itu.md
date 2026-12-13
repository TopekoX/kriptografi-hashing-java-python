# Apa itu SSH?

!!! tip "Bahasa sederhananya"
    SSH adalah cara mengetik perintah di komputer yang jauh lewat sambungan terkunci, seolah Anda duduk di depannya.

**SSH** (*Secure Shell*) dipakai untuk mengelola server, menyalin berkas (`scp`, `sftp`), dan mengirim kode ke layanan Git. Pendahulunya, **Telnet**, mengirim semua ketikan termasuk kata sandi sebagai teks polos.

SSH memberi tiga hal:

| Jaminan | Alat |
|---|---|
| Orang lain tidak bisa membaca | Enkripsi [AES](../aes/index.md) atau ChaCha20 |
| Anda tersambung ke server yang benar | Kunci milik server |
| Server tahu bahwa ini Anda | Kata sandi atau **kunci** milik Anda |

## Gambaran contoh

![Ani membuat kunci, memeriksa server lewat sidik jari, lalu membuktikan diri dengan tanda tangan](../assets/images/ssh-cerita.svg)

Perhatikan bahwa pemeriksaannya **dua arah**. Ani memeriksa server, dan server memeriksa Ani.

## Kata sandi atau kunci?

| | Kata sandi | Kunci |
|---|---|---|
| Yang dikirim ke server | Sandinya (di dalam sambungan terkunci) | Hanya tanda tangan |
| Bisa ditebak | Ya, server di internet terus dicoba | Praktis tidak |
| Jika server diretas | Sandi bisa dicatat | Kunci privat tetap aman |

Karena itu server yang baik hanya menerima kunci.

Berikutnya: [Cara Kerja](cara-kerja.md).
