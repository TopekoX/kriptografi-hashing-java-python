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

**Sertifikat** mengikat kunci publik ke nama situs, dan ditandatangani oleh otoritas sertifikat yang dipercaya peramban.

Kunci ECDH dibuat baru setiap sesi, sehingga bocornya kunci server di kemudian hari tidak membuka percakapan lama (*forward secrecy*).

## TLS 1.3 dibanding 1.2

- Jabat tangan cukup **satu** perjalanan bolak-balik, bukan dua.
- Algoritma lama seperti DES, RC4, dan pertukaran kunci RSA dihapus.

Berikutnya: [Keamanan Wi-Fi](wifi.md).
