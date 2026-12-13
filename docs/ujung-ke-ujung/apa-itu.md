# Apa itu Enkripsi Ujung ke Ujung?

!!! tip "Bahasa sederhananya"
    Pesan dikunci di ponsel pengirim dan baru dibuka di ponsel penerima. Perusahaan penyedia aplikasi pun hanya melihat data acak.

**Enkripsi ujung ke ujung** (*end-to-end encryption*, E2EE) berarti hanya kedua **ujung** percakapan yang memegang kunci.

Bandingkan dengan [HTTPS](../penerapan/tls.md) biasa:

| | Hanya TLS | Ujung ke ujung |
|---|---|---|
| Penyadap di jaringan | Tidak bisa membaca | Tidak bisa membaca |
| Server penyedia | **Bisa membaca** | Tidak bisa membaca |
| Contoh | Surel biasa, sebagian besar situs | Signal, WhatsApp |

TLS mengunci perjalanan dari Anda ke server. Di server, pesan terbuka kembali.

## Gambaran contoh

![Ani dan Budi menyepakati rahasia, mengirim pesan terkunci, dan server tidak bisa membukanya](../assets/images/e2e-cerita.svg)

Server berperan seperti tukang pos yang hanya membawa kotak terkunci. Ia tahu siapa mengirim kepada siapa dan kapan, tetapi tidak isinya.

## Bahan yang dipakai

Semuanya sudah Anda pelajari:

| Kebutuhan | Alat |
|---|---|
| Menyepakati rahasia dari jauh | [Diffie-Hellman](../diffie-hellman/index.md) pada kurva (X25519) |
| Menurunkan banyak kunci | [HKDF](../turunan-kunci/hkdf.md) atau HMAC |
| Mengunci pesan | [AEAD](../autentikasi-pesan/aead.md) |
| Membuktikan identitas | [Tanda tangan](../tanda-tangan/index.md) dan nomor aman |

Berikutnya: [Cara Kerja](cara-kerja.md).
