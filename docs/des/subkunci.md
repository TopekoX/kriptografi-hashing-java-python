# Permutasi dan Subkunci

!!! tip "Bahasa sederhananya"
    DES punya satu kunci, tetapi 16 ronde. Halaman ini menjelaskan cara membuat **16 potongan kunci berbeda** dari satu kunci itu.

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

## Penjelasan

**Apa itu permutasi?** Sekadar memindahkan urutan. Jika masukan `ABCD` dan tabelnya `3 1 4 2`, hasilnya `CADB`: posisi pertama mengambil huruf ke-3, posisi kedua huruf ke-1, dan seterusnya. Tabel DES bekerja sama persis, hanya lebih panjang.

**Membaca diagram subkunci:**

1. Kunci 64 bit dibuang 8 bit pemeriksanya, tersisa 56.
2. Dibelah dua, masing-masing 28 bit.
3. Tiap ronde, kedua belahan diputar satu atau dua langkah.
4. Dari hasil putaran dipilih 48 bit sebagai subkunci ronde itu.

Karena diputar terlebih dahulu, pilihan 48 bit tiap ronde jatuh pada bit yang berbeda.

Berikutnya: [Fungsi Ronde dan S-box](fungsi-ronde.md).
