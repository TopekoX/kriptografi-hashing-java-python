# Apa itu PKI?

!!! tip "Bahasa sederhananya"
    PKI adalah sistem "penjamin identitas" di internet: lembaga tepercaya menyatakan bahwa sebuah kunci memang milik sebuah nama.

Anda membuka situs bank, dan server mengirim kunci publiknya. Dari mana Anda tahu kunci itu milik bank, bukan milik penyerang di tengah jalan?

Bertemu langsung tidak mungkin. Jalan keluarnya meminjam kepercayaan: **ada pihak yang sudah Anda percaya, dan pihak itu menjamin kunci tersebut.** Mirip KTP: Anda percaya identitas seseorang karena kartunya diterbitkan instansi resmi dan sulit dipalsukan.

## Gambaran contoh

Toko online `toko.contoh` ingin pengunjung yakin bahwa mereka benar-benar tersambung ke toko itu.

![Pemilik toko meminta sertifikat ke CA, browser memeriksanya, dan penipu ditolak](../assets/images/pki-cerita.svg)

| Dalam cerita | Di kehidupan sehari-hari |
|---|---|
| CA | Instansi yang menerbitkan KTP |
| Sertifikat | KTP milik situs |
| Browser | Petugas yang memeriksa keaslian KTP |

## Pelaku

| Pelaku | Tugas |
|---|---|
| **CA** (*Certificate Authority*) | Menerbitkan dan mencabut sertifikat |
| **RA** (*Registration Authority*) | Memeriksa identitas pemohon |
| Pemilik sertifikat | Menyimpan kunci privat |
| Pihak pengandal (*relying party*) | Memeriksa sertifikat, misalnya browser |

## Tanpa dan dengan PKI

```mermaid
sequenceDiagram
    participant U as Browser
    participant S as Server
    S->>U: sertifikat (nama + kunci publik + tanda tangan CA)
    U->>U: periksa dengan kunci CA yang sudah dimiliki
    S->>U: bukti menguasai kunci privat
```

Sertifikat saja bisa disalin siapa pun. Karena itu server juga harus **membuktikan** memegang kunci privatnya dengan menandatangani data jabat tangan.

## Alternatif

| Model | Kepercayaan berasal dari |
|---|---|
| PKI | CA terpusat |
| *Web of trust* (PGP) | Sesama pengguna |
| *Trust on first use* (SSH) | Sambungan pertama |

## Penjelasan

**Masalahnya dengan cerita:** Anda menerima surat berisi "ini kunci bank Anda". Tanpa penjamin, Anda tidak bisa tahu apakah surat itu dari bank atau dari penipu.

**Siapa melakukan apa:** CA itu seperti notaris. RA petugas loket yang memeriksa dokumen. Pemilik sertifikat adalah situs, dan pihak pengandal adalah Anda lewat browser.

**Membaca diagram:** server mengirim "kartu identitas", browser memeriksanya, lalu server membuktikan bahwa ia memang pemegang kartu itu.

Berikutnya: [Sertifikat Digital](sertifikat.md).
