# Keamanan SSH

!!! tip "Bahasa sederhananya"
    Protokolnya kuat. Yang biasanya bocor adalah kunci yang disimpan sembarangan atau peringatan yang diabaikan.

## Kesalahan yang sering terjadi

| Kesalahan | Akibat | Cara yang benar |
|---|---|---|
| Menjawab "yes" tanpa mencocokkan sidik jari | Bisa tersambung ke [penyusup](../memecahkan-diffie-hellman/mitm.md) | Cocokkan pada pertemuan pertama |
| Mengabaikan peringatan kunci berubah | Sama | Tanyakan pengelola server |
| Kunci privat tanpa passphrase | Berkas dicuri = akses terbuka | Pakai passphrase |
| Kunci privat diunggah ke Git | Siapa pun bisa masuk | Hanya berkas `.pub` yang boleh dibagikan |
| Satu kunci disalin ke semua perangkat | Sulit dicabut | Satu kunci tiap perangkat |

## Melindungi server

Pengaturan yang umum di `/etc/ssh/sshd_config`:

```text
PasswordAuthentication no
PermitRootLogin no
```

Baris pertama mematikan masuk dengan kata sandi, sehingga serangan tebak sandi tidak berguna. **Pastikan kunci Anda sudah berfungsi** sebelum menerapkannya, agar tidak terkunci di luar.

## Hak akses berkas

```bash
chmod 700 ~/.ssh
chmod 600 ~/.ssh/id_ed25519
```

SSH menolak memakai kunci privat yang bisa dibaca pengguna lain.

## ssh-agent

Agar passphrase tidak diketik berulang, `ssh-agent` menyimpan kunci yang sudah dibuka di memori:

```bash
ssh-add ~/.ssh/id_ed25519
```

## Jika kunci bocor

1. Hapus kunci publiknya dari semua `authorized_keys` dan layanan Git.
2. Buat pasangan kunci baru.
3. Periksa catatan masuk server.

Berikutnya: [Kuis](kuis.md).
