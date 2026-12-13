# Memeriksa Keutuhan Berkas

!!! tip "Bahasa sederhananya"
    Checksum membantu memastikan berkas yang Anda unduh **tidak rusak atau berubah**.

Penyedia unduhan sering menampilkan **checksum**, misalnya SHA-256. Penerima menghitung ulang hash berkasnya; jika sama, berkas tidak rusak di perjalanan.

Karena [efek longsor](../hashing/sifat.md), perubahan satu byte saja menghasilkan hash yang sama sekali berbeda.

Git memakai gagasan serupa: setiap *commit* dan berkas dikenali lewat hash isinya.

!!! warning "Checksum saja tidak mencegah pemalsuan"
    Penyerang yang bisa mengganti berkas di situs mungkin juga bisa mengganti checksum-nya. Untuk membuktikan keaslian diperlukan **tanda tangan digital**, atau checksum yang diperoleh lewat saluran tepercaya lain.

## Penjelasan

**Langkah praktik di Linux:**

```bash
sha256sum nama-berkas
```

Bandingkan hasilnya dengan angka di situs penyedia. Di Windows PowerShell dapat memakai `Get-FileHash`.

**Cukup bandingkan seluruhnya**, jangan hanya beberapa karakter awal.

**Batasnya:** jika penjahat menguasai situsnya, ia mengganti berkas sekaligus angkanya. Tanda tangan digital menutup celah itu karena ia tidak punya kunci privat pembuat.

Berikutnya: [Blockchain](blockchain.md).
