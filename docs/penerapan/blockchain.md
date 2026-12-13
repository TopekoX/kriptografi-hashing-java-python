# Blockchain dan Mata Uang Kripto

!!! tip "Bahasa sederhananya"
    Blockchain adalah **buku catatan yang halamannya saling mengunci**: mengubah satu halaman membuat semua halaman sesudahnya tidak cocok.

**Blockchain** adalah deretan blok data yang saling tersambung lewat hash. Setiap peserta jaringan bisa menyimpan salinannya, sehingga tidak diperlukan satu pihak pusat yang memegang buku besar.

![Setiap blok menyimpan hash blok sebelumnya](../assets/images/blockchain.svg)

## Penjelasan gambar

Gambar itu memperlihatkan tiga blok, dibaca dari **kiri ke kanan**. Anggap tiap kotak sebagai satu halaman buku kas.

### Isi tiap kotak

| Tulisan di kotak | Artinya |
|---|---|
| Blok 0, 1, 2 | Nomor urut halaman |
| `Awal`, `Ani → Budi 5` | **Data**: catatan yang disimpan. `Ani → Budi 5` berarti Ani mengirim 5 koin ke Budi |
| hash sebelumnya (cokelat) | Salinan sidik jari blok di sebelah kirinya |
| hash blok ini (hijau) | Sidik jari blok itu sendiri, dihitung dari **semua isinya**, termasuk tulisan cokelat |

`000002…` adalah awal dari [hash](../hashing/index.md) yang sebenarnya panjangnya 64 karakter. Titik-titik berarti sisanya dipotong.

### Arti panah jingga

Panah menunjukkan bahwa tulisan **hijau** satu blok disalin menjadi tulisan **cokelat** blok berikutnya.

| Dari | Hash blok ini | Disalin ke |
|---|---|---|
| Blok 0 | `000002…` | hash sebelumnya milik Blok 1 |
| Blok 1 | `0000c5…` | hash sebelumnya milik Blok 2 |

Itulah "rantai" pada kata *blockchain*. Blok 0 adalah blok pertama, sehingga tidak punya pendahulu dan diisi deretan nol.

### Jika seseorang curang

Misalkan isi Blok 1 diubah dari `Ani → Budi 5` menjadi `Ani → Budi 500`.

1. Hash Blok 1 dihitung ulang. Hasilnya bukan lagi `0000c5…`, melainkan `7d23d2…`.
2. Blok 2 masih mencatat `0000c5…`.
3. Keduanya tidak cocok, sehingga **kecurangan ketahuan** oleh siapa pun yang memeriksa.

```mermaid
flowchart LR
    B1["Blok 1 diubah<br>hash kini 7d23d2…"] -. "tidak cocok" .-x B2["Blok 2<br>mencatat 0000c5…"]
```

### Mengapa hash-nya diawali banyak nol?

Itu syarat yang sengaja dibuat: hash sebuah blok harus diawali sedikitnya **empat nol**. Untuk memenuhinya, komputer menambahkan angka coba-coba bernama **nonce** (tidak ditampilkan di gambar), lalu mengubahnya terus sampai berhasil. Blok 1 baru memenuhi syarat pada nonce **30827**.

Akibatnya, orang yang curang harus mencari nonce baru untuk Blok 1, lalu juga untuk Blok 2 dan semua blok sesudahnya. Anda bisa mencobanya lewat [Blockchain Mini](python-blockchain.md).

## Penambangan

Agar mengubah riwayat tidak murah, Bitcoin mensyaratkan hash blok berada di bawah target tertentu. Penambang terus mengganti angka **nonce** sampai syarat itu terpenuhi. Cara ini disebut *proof of work*.

Mengubah blok lama berarti menambang ulang blok itu **dan semua blok sesudahnya**, lebih cepat daripada seluruh jaringan.

## Kriptografi yang dipakai Bitcoin

| Kebutuhan | Alat |
|---|---|
| Menyambung blok dan *proof of work* | SHA-256 (dua kali) |
| Membuktikan pemilik dana | Tanda tangan pada kurva secp256k1 ([ECDSA](../kurva-eliptik/ecdsa.md), dan Schnorr sejak 2021) |

Transaksi Bitcoin **tidak dienkripsi**. Semua orang bisa membacanya; tanda tangan hanya membuktikan bahwa pemilik dana yang membuatnya.

## Penjelasan

**Penambangan, analoginya** melempar dadu sampai keluar angka tertentu: tidak ada cara pintar, hanya mencoba nonce berkali-kali. Memeriksa hasilnya cukup sekali hitung.

**Terbuka, bukan rahasia:** semua orang bisa melihat transaksi; kriptografi di sini menjaga keaslian dan urutan, bukan kerahasiaan.

Berikutnya: [HTTPS dan TLS](tls.md).
