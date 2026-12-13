# Blockchain dan Mata Uang Kripto

**Blockchain** adalah deretan blok data yang saling tersambung lewat hash. Setiap peserta jaringan bisa menyimpan salinannya, sehingga tidak diperlukan satu pihak pusat yang memegang buku besar.

![Setiap blok menyimpan hash blok sebelumnya](../assets/images/blockchain.svg)

## Penambangan

Agar mengubah riwayat tidak murah, Bitcoin mensyaratkan hash blok berada di bawah target tertentu. Penambang terus mengganti angka **nonce** sampai syarat itu terpenuhi. Cara ini disebut *proof of work*.

Mengubah blok lama berarti menambang ulang blok itu **dan semua blok sesudahnya**, lebih cepat daripada seluruh jaringan.

## Kriptografi yang dipakai Bitcoin

| Kebutuhan | Alat |
|---|---|
| Menyambung blok dan *proof of work* | SHA-256 (dua kali) |
| Membuktikan pemilik dana | Tanda tangan pada kurva secp256k1 ([ECDSA](../kurva-eliptik/ecdsa.md), dan Schnorr sejak 2021) |

Transaksi Bitcoin **tidak dienkripsi**. Semua orang bisa membacanya; tanda tangan hanya membuktikan bahwa pemilik dana yang membuatnya.

Berikutnya: [HTTPS dan TLS](tls.md).
