# Apa itu SHA-256?

!!! tip "Bahasa sederhananya"
    SHA-256 adalah fungsi hash yang paling umum dipakai: masukan apa pun menjadi 64 karakter heksadesimal.

**SHA-256** adalah fungsi hash dengan keluaran 256 bit, anggota keluarga **SHA-2** yang dirancang NSA dan dibakukan NIST pada 2001 (kini **FIPS 180-4**).

## Dipakai di mana?

| Pemakaian | Peran SHA-256 |
|---|---|
| Sertifikat dan [HTTPS](../penerapan/tls.md) | Hash yang ditandatangani |
| [Bitcoin](../penerapan/blockchain.md) | Sambungan blok dan penambangan |
| Unduhan perangkat lunak | Memeriksa keutuhan berkas |
| [HMAC](../autentikasi-pesan/hmac.md) | Inti perhitungan tag |

## Gambaran besar

Bayangkan sebuah **blender** dengan wadah berisi 256 bit. Pesan dipotong-potong, lalu dimasukkan satu per satu. Tiap potongan diaduk bersama isi wadah. Isi wadah di akhir adalah hash-nya.

| Tahap | Yang terjadi |
|---|---|
| 1. Padding | Pesan dilengkapi agar kelipatan 512 bit |
| 2. Pemotongan | Menjadi blok 512 bit (64 byte) |
| 3. Kompresi | Tiap blok mengubah keadaan 256 bit |
| 4. Keluaran | Keadaan akhir |

## Istilah

| Istilah | Arti |
|---|---|
| Keadaan (*state*) | Delapan kata 32 bit yang terus diperbarui |
| Fungsi kompresi | Pengaduk: (keadaan, blok) menjadi keadaan baru |
| Ronde | Satu putaran pengadukan; ada 64 per blok |
| Jadwal pesan | 16 kata blok yang diperluas menjadi 64 kata |

## Penjelasan

**Contoh nyata:** hash dari `abc` selalu `ba7816bf...15ad`, di komputer mana pun dan kapan pun.

**Empat tahap dengan analogi memasak:**

| Tahap | Ibaratnya |
|---|---|
| Padding | Menggenapkan bahan agar pas takaran |
| Pemotongan | Membagi per porsi |
| Kompresi | Mengaduk porsi ke dalam adonan |
| Keluaran | Adonan akhir |

**Kata 32 bit** adalah satu kelompok 32 angka 0 dan 1. Delapan kata berarti 256 bit.

Berikutnya: [Konstruksi Merkle-Damgård](merkle-damgard.md).
