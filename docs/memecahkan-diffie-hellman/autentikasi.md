# Autentikasi

!!! tip "Bahasa sederhananya"
    Untuk mengusir penyusup, setiap pihak harus **membuktikan identitasnya**, bukan hanya mengirim angka.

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

## Penjelasan

**Mengapa hash tidak cukup?** Hash seperti menghitung jumlah huruf: siapa pun bisa. Jika penyusup mengganti surat, ia tinggal menghitung ulang jumlahnya.

**Yang dibutuhkan** adalah sesuatu yang hanya dimiliki pengirim asli:

- HMAC: kunci yang sudah dibagi sebelumnya;
- tanda tangan digital: kunci privat.

**Membaca diagram:** setiap angka dikirim beserta tanda tangannya. Penerima memeriksa dengan kunci publik pengirim sebelum memakai angka itu. Jika penyusup mengganti angkanya, pemeriksaan gagal dan percakapan dihentikan.

Berikutnya: [Kuis](kuis.md).
