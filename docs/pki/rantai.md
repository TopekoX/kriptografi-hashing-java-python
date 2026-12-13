# Rantai Kepercayaan

!!! tip "Bahasa sederhananya"
    Kepercayaan diteruskan berantai: Anda percaya CA akar, CA akar menjamin CA menengah, CA menengah menjamin situs.

```mermaid
flowchart TB
    R["CA Akar<br>(ada di perangkat Anda)"] -->|menandatangani| I["CA Menengah"]
    I -->|menandatangani| S["Sertifikat server"]
```

Sistem operasi dan browser membawa daftar **CA akar** yang dipercaya. Akar menandatangani dirinya sendiri; ia dipercaya karena ada di daftar itu. Kunci privatnya disimpan ketat, sehingga pekerjaan sehari-hari dilakukan **CA menengah**.

## Yang diperiksa

1. Nama cocok dengan alamat yang dituju.
2. Belum kedaluwarsa.
3. Setiap tanda tangan sah sampai ke akar yang dipercaya.
4. Penerbit memang diizinkan menerbitkan sertifikat.
5. Belum dicabut.

Jika salah satu gagal, sambungan harus ditolak.

## Pencabutan

Jika kunci privat bocor, sertifikatnya dicabut sebelum kedaluwarsa, lewat daftar **CRL** atau layanan **OCSP**.

!!! note
    Sertifikat hanya menyatakan bahwa pemegang kunci menguasai nama itu, **bukan** bahwa situsnya jujur. Situs penipu pun bisa memiliki HTTPS.

## Penjelasan

**Analogi sekolah:** kementerian mengakui sekolah, sekolah menandatangani ijazah. Perusahaan yang percaya kementerian bisa menerima ijazah itu tanpa mengenal sekolahnya.

**Membaca diagram** dari atas: tiap panah berarti "menandatangani". Pemeriksaan berjalan dari bawah ke atas sampai bertemu CA yang sudah tersimpan di perangkat Anda.

**Mengapa ada CA menengah?** Kunci akar sangat berharga, sehingga disimpan terpisah dan jarang dipakai. Jika kunci menengah bocor, cukup menengah itu yang diganti.

Berikutnya: [Contoh Pemeriksaan](contoh.md).
