# Permutasi dan Subkunci

## Membaca tabel permutasi

DES memakai tabel tetap. Angka di posisi ke-$n$ menyatakan **bit masukan mana** yang menjadi bit keluaran ke-$n$. Awal tabel permutasi awal (IP):

```text
58 50 42 34 26 18 10 2 ...
```

Artinya bit keluaran pertama diambil dari bit masukan ke-58, bit kedua dari bit ke-50, dan seterusnya. Permutasi akhir adalah kebalikan persis dari IP.

## Geser melingkar

Bit digeser ke kiri, dan bit yang keluar di ujung kiri masuk lagi dari kanan:

```text
01001000  --geser 1-->  10010000
10010000  --geser 1-->  00100001
```

## Membuat 16 subkunci

```mermaid
flowchart TD
    K[Kunci 64 bit] --> P1[PC-1: tersisa 56 bit]
    P1 --> S[Belah: C dan D, masing-masing 28 bit]
    S --> G[Geser kiri C dan D]
    G --> P2[PC-2: pilih 48 bit]
    P2 --> SK[Subkunci ronde]
    G -->|dipakai lagi| G
```

Banyak geseran tiap ronde:

| Ronde | Geser |
|---|---:|
| 1, 2, 9, 16 | 1 bit |
| Lainnya | 2 bit |

Geseran menumpuk dari ronde ke ronde. Totalnya 28, sehingga $C$ dan $D$ kembali ke posisi awal setelah ronde ke-16.

Berikutnya: [Fungsi Ronde dan S-box](fungsi-ronde.md).
