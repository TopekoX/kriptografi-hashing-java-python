# Autentikasi

Solusinya: setiap pihak harus bisa **membuktikan** bahwa nilai yang diterima memang dari lawan bicaranya.

## Mengapa hash saja tidak cukup?

SHA-256 tidak memakai rahasia. Siapa pun bisa menghitungnya. Mallory tinggal mengirim nilai palsu **beserta hash dari nilai palsu itu**, dan pemeriksaannya lolos.

Bukti keaslian harus melibatkan sesuatu yang **tidak dimiliki penyerang**.

| Cara | Rahasia yang dipakai | Catatan |
|---|---|---|
| Hash | Tidak ada | **Tidak mencegah** serangan |
| HMAC | Kunci bersama yang sudah dibagi | Perlu pertukaran kunci sebelumnya |
| Tanda tangan digital | Kunci privat pengirim | Cukup kunci publik yang dipercaya |

## Tanda tangan dan sertifikat

```mermaid
sequenceDiagram
    participant A as Alice
    participant B as Bob
    A->>B: gᵃ + tanda tangan Alice
    B->>B: periksa dengan kunci publik Alice
    B->>A: gᵇ + tanda tangan Bob
    A->>A: periksa dengan kunci publik Bob
```

Mallory tidak punya kunci privat Alice, sehingga tidak bisa menandatangani nilai palsu atas nama Alice.

Kunci publik itu sendiri harus dipercaya. Pada HTTPS, **sertifikat** yang ditandatangani otoritas tepercaya mengikat kunci publik ke nama situs. Biasanya hanya server yang dibuktikan identitasnya.

Berikutnya: [Kuis](kuis.md).
