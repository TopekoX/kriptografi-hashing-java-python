# Praktik

!!! tip "Bahasa sederhananya"
    Empat perintah: buat kunci, pasang kunci publik di server, masuk, dan cek sidik jari.

Perintah berikut memakai OpenSSH, tersedia di Linux, macOS, dan Windows terbaru.

## 1. Membuat kunci

```bash
ssh-keygen -t ed25519 -C "ani@laptop"
```

Tekan Enter untuk lokasi bawaan, lalu isi **passphrase**. Passphrase mengenkripsi kunci privat di komputer Anda, sehingga laptop yang dicuri tidak langsung membuka server.

Dua berkas akan muncul: `id_ed25519` (rahasia) dan `id_ed25519.pub`. Isi berkas publik seperti ini:

```text
ssh-ed25519 AAAAC3NzaC1lZDI1NTE5AAAA... ani@laptop
```

## 2. Memasang kunci publik di server

```bash
ssh-copy-id ani@server.contoh
```

Perintah itu menambahkan isi berkas `.pub` ke `authorized_keys`. Kali ini Anda masih diminta kata sandi.

## 3. Masuk

```bash
ssh ani@server.contoh
```

Pada pertemuan pertama muncul sidik jari server dan pertanyaan apakah Anda percaya. **Cocokkan** dengan sidik jari yang diberikan pengelola server.

## 4. Melihat sidik jari

```bash
ssh-keygen -lf ~/.ssh/id_ed25519.pub
```

```text
256 SHA256:AOkovrSlUUUK4fM9Lz5nFEaXzuLbax0+qs531AUAgog ani@laptop (ED25519)
```

Sidik jari adalah SHA-256 dari isi kunci publik, ditulis dalam Base64. Nilai Anda pasti berbeda.

## Jika sidik jari server berubah

SSH menampilkan peringatan `REMOTE HOST IDENTIFICATION HAS CHANGED`. Jangan langsung dihapus. Tanyakan dulu apakah server memang dipasang ulang. Bila ya:

```bash
ssh-keygen -R server.contoh
```

Berikutnya: [Keamanan SSH](keamanan.md).
