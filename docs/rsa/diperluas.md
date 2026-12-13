# Euclidean Diperluas

!!! tip "Bahasa sederhananya"
    Ini adalah Euclidean yang sambil jalan **mencatat cara mendapatkan hasilnya**, sehingga invers langsung diperoleh.

Selain FPB, algoritma ini mencari $x$ dan $y$ yang memenuhi:

$$
a x + b y = \text{FPB}(a, b)
$$

Jika FPB-nya 1, maka $ax \equiv 1 \pmod b$, artinya **$x$ adalah invers $a$ modulo $b$**.

## Contoh: mencari d

Cari invers 17 modulo 2668. Jalankan Euclidean biasa:

$$
2668 = 156 \times 17 + 16 \qquad 17 = 1 \times 16 + 1
$$

Lalu substitusi balik dari persamaan terakhir:

$$
1 = 17 - 16 = 17 - (2668 - 156 \times 17) = 157 \times 17 - 1 \times 2668
$$

Jadi $d = 157$. Jika $x$ bernilai negatif, tambahkan modulusnya.

## Versi rekursif

Misalkan pemanggilan $(b, a \bmod b)$ sudah memberi $x_1$ dan $y_1$. Maka untuk $(a, b)$:

$$
x = y_1, \qquad y = x_1 - \lfloor a / b \rfloor \cdot y_1
$$

## Jejak tumpukan pemanggilan

Pemanggilan turun sampai $b = 0$, lalu nilai $x$ dan $y$ dihitung saat naik kembali. Baca kolom kiri dari atas, dan kolom kanan dari bawah.

| Pemanggilan `(a, b)` | Nilai kembali `(g, x, y)` |
|---|---|
| `(17, 2668)` | `(1, 157, -1)` |
| `(2668, 17)` | `(1, -1, 157)` |
| `(17, 16)` | `(1, 1, -1)` |
| `(16, 1)` | `(1, 0, 1)` |
| `(1, 0)` | `(1, 1, 0)` ← kasus dasar |

## Penjelasan

**Versi sederhana dengan 3 modulo 7:**

1. $7 = 2 \times 3 + 1$.
2. Balik persamaannya: $1 = 7 - 2 \times 3$.
3. Koefisien milik 3 adalah $-2$. Karena negatif, tambahkan 7: hasilnya **5**.

Cocok dengan cara coba-coba: $3 \times 5 = 15$, sisa 1.

**Rekursif** artinya fungsi memanggil dirinya dengan angka yang lebih kecil sampai soalnya sepele, lalu jawabannya dirakit saat kembali. Tabel "jejak tumpukan" memperlihatkan perjalanan turun dan naik itu; tidak perlu dihafal.

Berikutnya: [Enkripsi Hibrida dan OAEP](hibrida.md).
