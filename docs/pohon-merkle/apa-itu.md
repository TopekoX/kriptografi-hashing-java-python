# Apa itu Pohon Merkle?

!!! tip "Bahasa sederhananya"
    Pohon Merkle meringkas banyak data menjadi **satu sidik jari**, dengan cara menggabungkan sidik jari berpasangan.

Ada sejuta transaksi. Bagaimana membuktikan satu transaksi termasuk di dalamnya, tanpa mengirim semuanya?

**Ralph Merkle** (1979) menyusun hash menjadi pohon: data di daun, tiap simpul adalah hash dari dua anaknya, dan puncaknya disebut **akar** (*root*).

```mermaid
flowchart TB
    R["akar"] --> AB["H(A, B)"]
    R --> CD["H(C, D)"]
    AB --> A["H(data 1)"]
    AB --> B["H(data 2)"]
    CD --> C["H(data 3)"]
    CD --> Dd["H(data 4)"]
```

## Sifat

- Mengubah satu data mengubah hash daunnya, induknya, sampai **akar**.
- Cukup menyimpan akar (32 byte) untuk mewakili seluruh data.

## Dipakai di mana?

| Sistem | Kegunaan |
|---|---|
| [Bitcoin](../penerapan/blockchain.md) | Meringkas transaksi dalam blok |
| Git | Berkas, folder, dan commit saling merujuk lewat hash |
| [Certificate Transparency](../pki/penerbitan.md) | Log sertifikat yang tidak bisa diubah diam-diam |
| Berbagi berkas antar pengguna | Memeriksa potongan satu per satu |

## Penjelasan

**Analogi turnamen:** 8 tim bertanding berpasangan sampai tersisa satu juara. Di sini yang "digabung" adalah hash, dan juaranya disebut akar.

**Membaca diagram** dari bawah: empat data di-hash, lalu dipasangkan menjadi dua, lalu menjadi satu.

Jika satu huruf pada data 3 diubah, hash-nya berubah, sehingga H(C, D) berubah, sehingga akar berubah. Perubahan sekecil apa pun ketahuan dari satu nilai saja.

Berikutnya: [Membangun Pohon](membangun.md).
