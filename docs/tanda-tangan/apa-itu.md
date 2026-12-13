# Apa itu Tanda Tangan Digital?

!!! tip "Bahasa sederhananya"
    Tanda tangan digital adalah bukti bahwa **Anda** menyetujui **dokumen ini**, dan bisa diperiksa siapa saja.

Tanda tangan di kertas menyatakan "saya menyetujui dokumen ini". Versi digitalnya **bukan** gambar coretan yang ditempel, melainkan bilangan hasil perhitungan atas isi dokumen dengan kunci privat.

## Dibanding tanda tangan basah

| Hal | Basah | Digital |
|---|---|---|
| Bentuk | Sama di semua dokumen | **Berbeda** untuk tiap dokumen |
| Bisa disalin ke dokumen lain | Ya, dengan difotokopi | Tidak, verifikasinya gagal |
| Mendeteksi isi diubah | Sulit | Pasti |
| Diperiksa oleh | Pencocokan mata | Perhitungan dengan kunci publik |

## Tiga algoritma dalam satu skema

1. **Pembangkit kunci**: menghasilkan pasangan privat dan publik.
2. **Penandatanganan**: (pesan, kunci privat) menjadi tanda tangan.
3. **Verifikasi**: (pesan, tanda tangan, kunci publik) menjadi sah atau tidak.

## Dipakai di mana?

| Tempat | Yang ditandatangani |
|---|---|
| [HTTPS](../penerapan/tls.md) | Sertifikat dan jabat tangan |
| Pembaruan perangkat lunak | Berkas paket |
| Git | Commit dan tag |
| [Blockchain](../penerapan/blockchain.md) | Transaksi |
| Dokumen elektronik | Berkas PDF |

Di Indonesia, tanda tangan elektronik diakui lewat UU ITE; yang tersertifikasi diterbitkan melalui penyelenggara sertifikasi elektronik.

## Penjelasan

**Mengapa tidak cukup gambar tanda tangan yang ditempel?** Gambar bisa disalin ke dokumen mana pun. Tanda tangan digital dihitung dari isi dokumen, sehingga jika dipindahkan ke dokumen lain, pemeriksaannya gagal.

**Tiga algoritma, ibaratnya:**

| Algoritma | Ibaratnya |
|---|---|
| Pembangkit kunci | Membuat stempel pribadi beserta alat pemeriksanya |
| Penandatanganan | Membubuhkan stempel pada dokumen |
| Verifikasi | Memeriksa apakah cap dan isi dokumen cocok |

Berikutnya: [Cara Kerja](cara-kerja.md).
