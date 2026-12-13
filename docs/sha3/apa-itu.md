# Apa itu SHA-3?

!!! tip "Bahasa sederhananya"
    SHA-3 adalah standar hash yang **desainnya berbeda** dari SHA-2, sebagai cadangan bila SHA-2 kelak bermasalah.

Setelah MD5 dan SHA-1 dipatahkan, NIST khawatir SHA-2, yang rancangannya mirip, menyusul. Pada 2007 diadakan **sayembara terbuka**. Pemenangnya **Keccak** (Bertoni, Daemen, Peeters, Van Assche), dibakukan sebagai **FIPS 202** pada 2015.

SHA-2 sampai sekarang **tetap aman**. SHA-3 adalah cadangan dengan dasar berbeda, bukan pengganti wajib.

## Anggota keluarga

| Fungsi | Keluaran | Catatan |
|---|---|---|
| SHA3-224/256/384/512 | Tetap | Setara SHA-2 |
| **SHAKE128, SHAKE256** | **Bebas** (XOF) | Keluaran sepanjang yang diminta |

XOF (*extendable-output function*) berguna untuk menurunkan kunci atau membuat padding.

## Dibanding SHA-2

| Hal | SHA-256 | SHA3-256 |
|---|---|---|
| Konstruksi | Merkle-Damgård | Spons |
| Keadaan dalam | 256 bit | 1600 bit |
| Length extension | Rentan | **Tidak** |
| Di perangkat lunak | Umumnya lebih cepat | Umumnya lebih lambat |

!!! note
    SHA3-256 dan *Keccak-256* (dipakai Ethereum) **berbeda**: byte padding-nya tidak sama.

## Penjelasan

**Analogi:** menyimpan uang di dua bank dengan sistem keamanan berbeda. Jika satu punya cacat, yang lain kemungkinan tidak ikut terkena.

**Kapan memilih SHA-3?** Jika standar di tempat Anda mewajibkannya, atau Anda membutuhkan SHAKE. Untuk keperluan biasa SHA-256 tetap pilihan yang baik.

**224, 256, 384, 512** adalah panjang hasil dalam bit; SHA3-256 menghasilkan 64 karakter heksadesimal.

Berikutnya: [Konstruksi Spons](spons.md).
