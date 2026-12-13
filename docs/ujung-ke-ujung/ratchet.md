# Kunci yang Terus Berganti

!!! tip "Bahasa sederhananya"
    Tiap pesan memakai kunci baru. Kunci lama dibuang, sehingga ponsel yang dibobol besok tidak membuka pesan kemarin.

## Masalah satu kunci

Jika semua pesan memakai satu kunci, sekali kunci itu bocor **seluruh riwayat** terbuka.

## Roda gigi satu arah

*Ratchet* adalah roda gigi yang hanya bisa berputar ke depan. Dari satu keadaan rantai dibuat dua hal:

```mermaid
flowchart LR
    R1["Rantai 1"] -->|"HMAC 'pesan'"| K1["Kunci pesan 1"]
    R1 -->|"HMAC 'rantai'"| R2["Rantai 2"]
    R2 -->|"HMAC 'pesan'"| K2["Kunci pesan 2"]
    R2 -->|"HMAC 'rantai'"| R3["Rantai 3"]
```

Setelah dipakai, rantai lama dan kunci pesan **dihapus**.

| Yang dicuri | Pesan lama | Sebab |
|---|---|---|
| Keadaan rantai 3 | Tetap aman | HMAC tidak bisa dibalik ke rantai 2 |
| Kunci pesan 2 saja | Hanya pesan 2 terbuka | Kunci pesan lain tidak bisa dihitung darinya |

Sifat ini disebut **forward secrecy** (kerahasiaan ke depan).

## Pulih setelah bocor

Roda gigi HMAC saja punya kelemahan: pencuri yang mendapat rantai 3 bisa **memutarnya sendiri** dan membaca pesan berikutnya.

Protokol Signal menambahkan roda gigi kedua: setiap kali percakapan berbalas, kedua pihak membuat pasangan Diffie-Hellman baru dan mencampurkan hasilnya ke rantai. Pencuri tidak ikut dalam pertukaran baru itu, sehingga kehilangan jejak. Gabungan keduanya disebut **Double Ratchet**.

| Roda gigi | Melindungi |
|---|---|
| HMAC | Pesan **sebelum** kebocoran |
| Diffie-Hellman | Pesan **sesudah** kebocoran |

Program di bab ini hanya membuat roda gigi yang pertama.

Berikutnya: [Contoh Perhitungan](contoh.md).
