# Serangan dan Praktik Aman

!!! tip "Bahasa sederhananya"
    Kebanyakan kebocoran pada JWT bukan karena HMAC-nya lemah, melainkan karena server salah memeriksa.

## 1. Algoritma `none`

Standar mengenal `"alg":"none"`, artinya tanpa cap. Server yang membaca algoritma **dari token** lalu menurutinya bisa menerima token buatan siapa saja.

**Obatnya:** server menentukan sendiri algoritma yang diterima.

## 2. Kunci lemah

Penyerang yang memegang satu token bisa mencoba jutaan kata **di komputernya sendiri**, tanpa menghubungi server. Jika capnya cocok, kunci ditemukan.

**Obatnya:** kunci acak minimal 32 byte, bukan kata atau kalimat.

```bash
openssl rand -base64 32
```

## 3. Token dicuri

Cap membuktikan token itu asli, **bukan** bahwa pembawanya pemilik asli. Siapa pun yang memegang token bisa memakainya.

| Tempat menyimpan di browser | Risiko |
|---|---|
| `localStorage` | Bisa dibaca skrip jahat di halaman |
| Cookie `HttpOnly`, `Secure`, `SameSite` | Tidak terbaca skrip; lebih aman |

Selalu kirim lewat [HTTPS](../penerapan/tls.md).

## 4. Tidak bisa dibatalkan

Jika Ani menekan "keluar", token yang sudah terlanjur disalin orang tetap sah sampai `exp`.

**Obatnya:** masa berlaku pendek (misalnya 15 menit), ditambah *refresh token* yang disimpan di server dan bisa dicabut.

## Daftar periksa

| Periksa | Alasan |
|---|---|
| Cap, dengan algoritma yang ditetapkan server | Keaslian |
| `exp` belum lewat | Token lama ditolak |
| `iss` dan `aud` sesuai | Token layanan lain ditolak |
| Pembandingan berwaktu tetap | Tidak bocor lewat waktu |

Pakailah pustaka yang teruji. Program di bab ini hanya untuk memahami isinya.

Berikutnya: [Kuis](kuis.md).
