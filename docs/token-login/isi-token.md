# Isi Token

!!! tip "Bahasa sederhananya"
    JWT terdiri atas tiga potong yang dipisah titik: keterangan, isi, dan cap. Dua potong pertama bisa dibaca siapa saja.

```text
eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9 . eyJzdWIiOiJhbmki... . ARrZ8x3XITLe...
└──────────── kepala ────────────┘   └────── isi ──────┘   └──── cap ────┘
```

| Bagian | Isi setelah dibaca |
|---|---|
| Kepala | `{"alg":"HS256","typ":"JWT"}` |
| Isi | `{"sub":"ani","peran":"pelanggan","exp":2000}` |
| Cap | 32 byte HMAC-SHA256 |

## Klaim yang umum

Tiap data di bagian isi disebut **klaim**.

| Klaim | Arti |
|---|---|
| `sub` | Pemilik token |
| `exp` | Batas berlaku (detik sejak 1970) |
| `iat` | Waktu diterbitkan |
| `iss` | Penerbit |
| `aud` | Untuk layanan mana |

`peran` pada contoh adalah klaim buatan aplikasi sendiri.

## Base64URL bukan enkripsi

Kepala dan isi hanya **diubah bentuknya** menjadi huruf yang aman ditaruh di alamat web. Tidak ada kunci, sehingga siapa pun bisa membaliknya.

!!! danger
    Jangan menaruh kata sandi, nomor kartu, atau rahasia apa pun di dalam JWT.

## Membuat cap

$$
\text{cap} = \text{HMAC}(\text{kunci},\ \text{kepala} \,\|\, \text{"."} \,\|\, \text{isi})
$$

Lambang $\|$ berarti "disambung". Cap dihitung atas kepala **dan** isi, sehingga mengubah salah satunya membuat cap tidak cocok.

## HS256 atau RS256?

| | HS256 | RS256 / ES256 / EdDSA |
|---|---|---|
| Jenis | HMAC, satu kunci | Tanda tangan, sepasang kunci |
| Yang bisa membuat token | Semua pemegang kunci | Hanya pemegang kunci privat |
| Cocok untuk | Satu aplikasi | Banyak layanan memeriksa, satu penerbit |

Berikutnya: [Contoh Perhitungan](contoh.md).
