# Contoh Padding dan SHAKE

!!! tip "Bahasa sederhananya"
    Halaman ini menunjukkan bagaimana pesan pendek dibuat pas satu blok, dan bagaimana SHAKE memberi keluaran sepanjang yang diinginkan.

## Padding pesan "abc"

Rate SHA3-256 adalah 136 byte. Pesan 3 byte dilengkapi menjadi satu blok penuh:

| Posisi byte | Isi | Keterangan |
|---|---|---|
| 0–2 | `61 62 63` | pesan |
| 3 | `06` | akhiran SHA-3 dan awal padding |
| 4–134 | `00` | pengisi |
| 135 | `80` | penutup |

Kasus khusus: pada pesan 135 byte hanya tersisa satu byte, sehingga keduanya digabung menjadi `86`. Pesan 136 byte memerlukan **dua blok**.

## Mengisi keadaan

Blok dibaca sebagai 17 lajur 64 bit, *little-endian*: byte pertama menjadi bit terendah. Lajur pertama untuk `abc` adalah `0000000006636261`.

Delapan lajur sisanya (512 bit) adalah kapasitas dan tidak diisi pesan.

## SHAKE: keluaran bebas

SHAKE memakai spons yang sama dengan akhiran `1F`. Untuk keluaran panjang, permutasi dijalankan lagi setiap bagian rate habis diperas.

```mermaid
flowchart LR
    M["pesan"] --> S["menyerap"]
    S --> P1["peras blok 1"]
    P1 --> F["permutasi f"]
    F --> P2["peras blok 2"]
    P2 --> L["..."]
```

```python
import hashlib

print(hashlib.shake_128(b"abc").hexdigest(8))
print(hashlib.shake_128(b"abc").hexdigest(16))
```

Keluaran pertama adalah **awalan** dari keluaran kedua. Karena itu, meminta panjang berbeda tidak menghasilkan nilai yang saling bebas.

## Kekuatan

| Fungsi | Terhadap tabrakan (maksimum) |
|---|---|
| SHAKE128 | 128 bit |
| SHAKE256 | 256 bit |

Keluaran yang dipendekkan mengurangi kekuatan itu: 16 byte hanya memberi 64 bit terhadap tabrakan.

## Penjelasan

**Little-endian** berarti byte pertama ditaruh di posisi paling kanan angka. Karena itu `61 62 63 06` terbaca sebagai `...06636261`.

**SHAKE, analoginya keran:** selama dibuka, air terus keluar. Mengambil 8 byte atau 16 byte hanya soal berapa lama keran dibuka; 8 byte pertama tetap sama.

**Akibat praktis:** jangan memakai SHAKE dengan panjang berbeda untuk membuat dua kunci yang harus saling bebas.

Berikutnya: [Kuis](kuis.md).
