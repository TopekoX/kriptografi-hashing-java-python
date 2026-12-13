# Bagaimana Sertifikat Diterbitkan

!!! tip "Bahasa sederhananya"
    Cara pemilik situs memperoleh sertifikat, dan apa yang diperiksa penerbitnya.

```mermaid
flowchart LR
    A["Buat pasangan kunci"] --> B["Kirim CSR<br>(nama + kunci publik)"]
    B --> C["CA memeriksa"]
    C --> D["CA menandatangani"]
    D --> E["Pasang di server"]
```

**Kunci privat tidak pernah dikirim** ke CA. CSR ditandatangani dengannya hanya sebagai bukti kepemilikan.

## Tingkat pemeriksaan

| Jenis | Yang diperiksa | Contoh pemakaian |
|---|---|---|
| **DV** (*Domain Validation*) | Penguasaan nama domain | Blog, sebagian besar situs |
| **OV** (*Organization Validation*) | Domain dan keberadaan organisasi | Perusahaan |
| **EV** (*Extended Validation*) | Pemeriksaan organisasi lebih ketat | Lembaga tertentu |

Kekuatan enkripsinya **sama**; yang berbeda hanya ketelitian pemeriksaan identitas.

## Otomatisasi

Protokol **ACME** (RFC 8555), dipakai antara lain oleh Let's Encrypt, meminta server membuktikan penguasaan domain, misalnya dengan menaruh berkas tertentu atau catatan DNS.

## Ketika CA gagal

Pada 2011, CA Belanda **DigiNotar** diretas dan menerbitkan sertifikat palsu. Ia dikeluarkan dari daftar kepercayaan dan bangkrut. Kini ada **Certificate Transparency**: sertifikat publik dicatat di log terbuka, sehingga penerbitan yang tidak semestinya bisa diketahui.

## Penjelasan

**Langkah dalam bahasa sehari-hari:**

1. Pemilik situs membuat sepasang kunci.
2. Ia mengisi formulir (CSR) berisi nama dan kunci publik.
3. CA menantang: "buktikan domain ini milik Anda".
4. Setelah terbukti, CA menandatangani.
5. Sertifikat dipasang di server.

**Contoh tantangan:** CA meminta menaruh teks acak tertentu di `toko.contoh`. Hanya orang yang menguasai situs itu yang bisa melakukannya.

Gembok di browser tidak berarti situsnya jujur, hanya bahwa sambungannya ke nama itu.

Berikutnya: [Rantai Kepercayaan](rantai.md).
