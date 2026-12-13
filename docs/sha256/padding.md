# Padding dan Jadwal Pesan

!!! tip "Bahasa sederhananya"
    Sebelum diaduk, pesan **dirapikan** agar panjangnya pas, lalu 16 potongannya dikembangkan menjadi 64.

## Padding

1. Tambahkan bit `1` (byte `80`).
2. Tambahkan nol sampai tersisa 64 bit di blok terakhir.
3. Tulis **panjang pesan asli** (dalam bit) pada 64 bit itu.

Untuk pesan `abc` (24 bit, atau `18` heksadesimal):

```text
61 62 63 80 00 00 00 00  00 00 00 00 00 00 00 00
00 00 00 00 00 00 00 00  00 00 00 00 00 00 00 00
00 00 00 00 00 00 00 00  00 00 00 00 00 00 00 00
00 00 00 00 00 00 00 00  00 00 00 00 00 00 00 18
```

Pesan 55 byte masih muat satu blok; 56 byte memerlukan dua.

## Jadwal pesan

Blok 512 bit dibagi menjadi 16 kata $w_0 \ldots w_{15}$, lalu diperluas:

$$
w_i = w_{i-16} + \sigma_0(w_{i-15}) + w_{i-7} + \sigma_1(w_{i-2}) \pmod{2^{32}}
$$

dengan $\sigma_0$ dan $\sigma_1$ gabungan **putar** dan **geser** yang di-XOR.

| Operasi 8 bit pada `10110010` | Hasil | Sifat |
|---|---|---|
| Putar kanan 3 | `01010110` | Bit yang keluar masuk lagi |
| Geser kanan 3 | `00010110` | Bit yang keluar hilang |

Perluasan ini membuat satu bit pesan memengaruhi banyak ronde.

## Penjelasan

**Mengapa panjang pesan ikut ditulis?** Agar `abc` dan `abc` diikuti beberapa nol tidak menghasilkan data olahan yang sama.

**Membaca kotak heksadesimal:** tiap pasangan adalah satu byte. `61 62 63` adalah huruf `a b c`, `80` adalah penanda akhir pesan, dan `18` di ujung berarti 24 bit.

**Jadwal pesan** seperti membuat banyak bumbu dari sedikit bahan: tiap ronde butuh satu kata, padahal blok hanya punya 16, sehingga 48 sisanya diracik dari yang ada.

Berikutnya: [Fungsi Kompresi](kompresi.md).
