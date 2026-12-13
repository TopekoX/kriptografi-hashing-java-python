# Apa itu Token Login?

!!! tip "Bahasa sederhananya"
    Setelah Anda masuk, server memberi "karcis" bercap. Selama karcisnya sah, Anda tidak perlu mengetik kata sandi lagi.

Web pada dasarnya **pelupa**: tiap permintaan berdiri sendiri. Server tidak otomatis tahu bahwa orang yang membuka keranjang belanja adalah orang yang tadi mengetik kata sandi.

Mengirim kata sandi pada setiap permintaan berbahaya dan lambat. Jalan keluarnya: kirim sandi **sekali**, lalu pakai bukti pengganti.

## Gambaran contoh

![Ani masuk dan mendapat token, memakainya pada permintaan berikut, dan token yang diubah ditolak](../assets/images/jwt-cerita.svg)

Seperti gelang di taman hiburan: diperiksa sekali di loket, lalu cukup ditunjukkan di tiap wahana.

## Dua cara

| | Sesi di server | Token bertanda (JWT) |
|---|---|---|
| Yang dibawa browser | Nomor acak | Data pengguna beserta cap |
| Server menyimpan | Daftar semua sesi | Hanya kunci |
| Memeriksa | Cari di daftar | Hitung ulang cap |
| Membatalkan | Mudah, hapus dari daftar | Sulit sebelum kedaluwarsa |

Keduanya sah dipakai. Untuk aplikasi kecil, sesi di server sering lebih sederhana dan aman. Token berguna bila banyak server harus memeriksa tanpa berbagi daftar sesi.

## Apa itu JWT?

**JWT** (*JSON Web Token*, RFC 7519) adalah format token yang paling umum. Capnya berupa [HMAC](../autentikasi-pesan/hmac.md) atau [tanda tangan digital](../tanda-tangan/index.md).

Berikutnya: [Isi Token](isi-token.md).
