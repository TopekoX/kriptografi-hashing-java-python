# HTTPS dan TLS

**HTTP** mengirim data sebagai teks polos. **HTTPS** adalah HTTP yang berjalan di atas **TLS** (*Transport Layer Security*), penerus SSL yang sudah tidak aman.

TLS memberi tiga hal: kerahasiaan, keutuhan, dan pembuktian identitas server.

## Jabat tangan TLS 1.3 (disederhanakan)

```mermaid
sequenceDiagram
    participant K as Klien
    participant S as Server
    K->>S: ClientHello + kunci ECDHE klien
    S->>K: ServerHello + kunci ECDHE server
    S->>K: Sertifikat + tanda tangan + Finished
    K->>K: periksa sertifikat dan tanda tangan
    K->>S: Finished
    K->>S: Permintaan HTTP (terenkripsi)
    S->>K: Tanggapan HTTP (terenkripsi)
```

| Tugas | Alat |
|---|---|
| Menyepakati kunci sesi | [ECDH](../kurva-eliptik/ecdh.md) sementara (atau Diffie-Hellman) |
| Membuktikan identitas server | Sertifikat dan tanda tangan digital (RSA atau ECDSA) |
| Mengenkripsi data | [AES](../aes/index.md)-GCM atau ChaCha20-Poly1305 |

**Sertifikat** mengikat kunci publik ke nama situs, dan ditandatangani oleh otoritas sertifikat yang dipercaya browser.

Kunci ECDH dibuat baru setiap sesi, sehingga bocornya kunci server di kemudian hari tidak membuka percakapan lama (*forward secrecy*).

## Penjelasan alur

Misalnya Anda mengetik `https://toko.contoh`. **Klien** adalah browser Anda, **server** adalah komputer toko. Sebelum satu pun data dikirim, keduanya harus menjawab dua pertanyaan: *apakah ini benar server toko?* dan *kunci apa yang kita pakai?*

### 1. ClientHello: browser menyapa

Browser mengirim:

- daftar versi TLS dan algoritma yang didukung;
- angka acak;
- **kunci publik ECDHE** sementara. Kunci privatnya disimpan sendiri.

### 2. ServerHello: server menjawab

Server memilih algoritma dari daftar itu, lalu mengirim angka acak dan **kunci publik ECDHE**-nya.

Sekarang kedua pihak bisa menghitung [rahasia bersama](../kurva-eliptik/ecdh.md) yang sama, walaupun rahasia itu tidak pernah dikirim. Dari rahasia itu diturunkan kunci sesi dengan [HKDF](../turunan-kunci/hkdf.md). Mulai titik ini, pesan jabat tangan sudah terenkripsi.

### 3. Server membuktikan identitasnya

Rahasia bersama saja belum cukup: browser belum tahu **dengan siapa** ia berbagi rahasia. Bisa jadi dengan [penyerang di tengah jalan](../memecahkan-diffie-hellman/mitm.md). Karena itu server mengirim:

| Pesan | Isi | Menjawab |
|---|---|---|
| Sertifikat | Nama situs dan kunci publik server, ditandatangani CA | Milik siapa kunci ini? |
| Tanda tangan | Tanda tangan atas seluruh percakapan sejauh ini, dengan kunci privat server | Apakah pengirim memegang kunci privatnya? |
| Finished | [MAC](../autentikasi-pesan/mac.md) atas percakapan | Apakah ada pesan yang diubah? |

### 4. Browser memeriksa

1. Nama pada [sertifikat](../pki/sertifikat.md) sama dengan `toko.contoh`?
2. Masih berlaku, dan ditandatangani CA yang dipercaya?
3. Tanda tangan server cocok dengan kunci publik di sertifikat?
4. Finished cocok?

Jika **satu saja gagal**, sambungan diputus dan browser menampilkan peringatan.

### 5. Finished dari browser

Browser mengirim Finished-nya sendiri, agar server tahu bahwa keduanya melihat percakapan yang sama.

### 6. Data mengalir

Permintaan dan tanggapan HTTP (halaman, kata sandi, isi keranjang belanja) dikirim dengan [enkripsi terautentikasi](../autentikasi-pesan/aead.md). Kunci untuk arah browser ke server berbeda dengan arah sebaliknya.

## Mengapa dua jenis kriptografi?

| Tahap | Jenis | Alasan |
|---|---|---|
| Jabat tangan | Asimetris | Bisa menyepakati kunci dan membuktikan identitas tanpa pernah bertemu |
| Pengiriman data | Simetris | Jauh lebih cepat |

## Apa yang masih terlihat?

Orang yang mengintip jaringan tidak bisa membaca isi halaman, tetapi masih bisa mengetahui alamat IP tujuan, biasanya juga **nama situs** (dikirim polos di ClientHello), serta ukuran dan waktu lalu lintas.

## TLS 1.3 dibanding 1.2

- Jabat tangan cukup **satu** perjalanan bolak-balik, bukan dua.
- Algoritma lama seperti DES, RC4, dan pertukaran kunci RSA dihapus.

Berikutnya: [Keamanan Wi-Fi](wifi.md).
