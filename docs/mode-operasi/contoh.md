# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    AES terlalu rumit dihitung tangan, jadi dipakai "AES mainan" berupa tabel 16 angka. Cara kerja modenya persis sama.

Agar bisa dihitung tangan, dipakai **cipher mainan 4 bit** berupa tabel pengganti. Ini bukan AES, tetapi mode bekerja dengan cara yang sama.

| x | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12 | 13 | 14 | 15 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| E(x) | 9 | 4 | 10 | 11 | 13 | 1 | 8 | 5 | 6 | 2 | 0 | 3 | 12 | 14 | 15 | 7 |

Pesan tiga blok: `0001`, `0001`, `1101` (1, 1, 13). Dua blok pertama sengaja sama.

## ECB

| Blok | E(p) | Ciphertext |
|---|---|---|
| `0001` | E(1) = 4 | `0100` |
| `0001` | E(1) = 4 | `0100` ← sama |
| `1101` | E(13) = 14 | `1110` |

## CBC, IV = `0011`

| Blok | p XOR sebelumnya | Ciphertext |
|---|---|---|
| `0001` | `0001` ⊕ `0011` = `0010` | E(2) = `1010` |
| `0001` | `0001` ⊕ `1010` = `1011` | E(11) = `0011` |
| `1101` | `1101` ⊕ `0011` = `1110` | E(14) = `1111` |

Blok yang sama kini menghasilkan ciphertext berbeda.

## CTR, penghitung mulai 5

| Penghitung | Aliran kunci | p ⊕ aliran |
|---|---|---|
| 5 | E(5) = `0001` | `0000` |
| 6 | E(6) = `1000` | `1001` |
| 7 | E(7) = `0101` | `1000` |

!!! tip "Coba sendiri"
    Buka ciphertext CTR dengan meng-XOR-kannya lagi dengan aliran kunci yang sama.

## Penjelasan

**Cara memakai tabel:** E(2) berarti lihat kolom `x = 2`, hasilnya 10.

**XOR dua angka 4 bit:** bandingkan bit demi bit; sama menjadi 0, beda menjadi 1.

```text
  0001
⊕ 0011
= 0010   (angka 2)
```

**Yang perlu diperhatikan** saat membandingkan tiga tabel: pesan blok 1 dan 2 sama. Lihat apakah hasilnya ikut sama. Pada ECB ya, pada CBC dan CTR tidak. Itulah inti perbedaan ketiganya.

Berikutnya: [Manipulasi Ciphertext](manipulasi.md).
