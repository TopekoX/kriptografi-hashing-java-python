# Sertifikat Digital

!!! tip "Bahasa sederhananya"
    Sertifikat adalah **kartu identitas digital**: berisi nama, kunci publik, masa berlaku, dan tanda tangan penerbit.

Tanpa pemeriksaan identitas, penyerang bisa menyisipkan kuncinya sendiri ([man in the middle](../memecahkan-diffie-hellman/mitm.md)).

**Sertifikat** mengikat nama dengan kunci publik, lalu ditandatangani pihak ketiga yang dipercaya, yaitu **CA** (*Certificate Authority*). Format bakunya **X.509**.

| Isian | Contoh | Guna |
|---|---|---|
| Subjek / SAN | `toko.contoh` | Nama pemilik |
| Kunci publik | RSA atau kurva eliptik | Yang dijamin |
| Penerbit | Nama CA | Siapa yang menjamin |
| Masa berlaku | Tanggal mulai dan akhir | Membatasi risiko |
| Kegunaan | Server, atau boleh menerbitkan | Membatasi wewenang |
| Tanda tangan | Dari penerbit | Mencegah isi diubah |

## Gambaran contoh

![Isi sertifikat: nama, kunci publik, penerbit, masa berlaku, kegunaan, dan tanda tangan CA](../assets/images/pki-isi.svg)

Nilai seperti `A41C…9F` hanya contoh; aslinya jauh lebih panjang.

Sertifikat bersifat **publik**. Yang dirahasiakan hanya kunci privat pemiliknya.

## Penjelasan

**Mengapa boleh publik?** Sama seperti nomor dan foto yang tercetak di kartu nama usaha. Mengetahuinya tidak membuat seseorang bisa menyamar, karena ia tetap tidak punya **kunci privat** pasangannya.

**SAN** (*Subject Alternative Name*) adalah daftar nama situs yang sah untuk sertifikat itu, misalnya `toko.contoh` dan `www.toko.contoh`.

**X.509** hanyalah nama format bakunya, seperti ukuran baku KTP, agar semua program bisa membacanya.

Berikutnya: [Penerbitan Sertifikat](penerbitan.md).
