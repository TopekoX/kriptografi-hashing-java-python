# Apa itu Kode OTP?

!!! tip "Bahasa sederhananya"
    OTP (*One-Time Password*) adalah kata sandi yang hanya berlaku sebentar dan sekali pakai, misalnya 6 angka yang berganti tiap 30 detik di ponsel Anda.

Kata sandi biasa punya kelemahan besar: **selalu sama**. Sekali bocor, lewat situs palsu atau basis data yang dicuri, orang lain bisa memakainya kapan saja.

**Autentikasi dua faktor** (2FA) menambah syarat kedua dari jenis yang berbeda:

| Faktor | Contoh |
|---|---|
| Sesuatu yang Anda **tahu** | Kata sandi, PIN |
| Sesuatu yang Anda **punya** | Ponsel, kunci fisik |
| Sesuatu yang ada pada **diri** Anda | Sidik jari, wajah |

Pencuri kata sandi masih harus memegang ponsel Anda.

## Gambaran contoh

![Ani mendaftar dengan kode QR, masuk dengan kode 6 digit, dan penipu yang hanya punya sandi ditolak](../assets/images/otp-cerita.svg)

Ada dua tahap. **Pendaftaran** dilakukan sekali: server membuat angka rahasia dan menampilkannya sebagai kode QR. **Masuk** dilakukan berkali-kali: ponsel menghitung kode dari angka rahasia itu dan jam saat ini.

Perhatikan bahwa ponsel tidak perlu internet. Ia hanya butuh rahasia yang sudah disimpan dan jam yang tepat.

## Jenis OTP

| Jenis | Cara mendapat kode | Catatan |
|---|---|---|
| SMS | Server mengirim kode | Bisa dialihkan lewat penipuan kartu SIM |
| **HOTP** | Dihitung dari penghitung | Penghitung kedua pihak harus selaras |
| **TOTP** | Dihitung dari waktu | Yang dipakai aplikasi autentikator |

Bab ini membahas HOTP dan TOTP, karena keduanya memakai [HMAC](../autentikasi-pesan/hmac.md) dan bisa Anda buat sendiri.

Berikutnya: [Cara Kerja](cara-kerja.md).
