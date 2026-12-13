# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    Pohon dibuat dengan hash mainan agar Anda bisa menghitung dan memeriksanya sendiri.

Hash mainan agar bisa dihitung tangan:

- daun: $h(x) = 7x \bmod 100$
- simpul: $g(a, b) = (3a + b) \bmod 100$

## Membangun

Data: 12, 34, 56, 78.

| Simpul | Hitungan | Hasil |
|---|---|---|
| daun 1 | 7 × 12 mod 100 | 84 |
| daun 2 | 7 × 34 mod 100 | 38 |
| daun 3 | 7 × 56 mod 100 | 92 |
| daun 4 | 7 × 78 mod 100 | 46 |
| kiri | (3 × 84 + 38) mod 100 | 90 |
| kanan | (3 × 92 + 46) mod 100 | 22 |
| **akar** | (3 × 90 + 22) mod 100 | **92** |

## Membuktikan data 56

Saudaranya: 46 (di kanan), lalu 90 (di kiri).

$$
g(92, 46) = 22 \qquad g(90, 22) = 92 \;✓
$$

## Jika data diubah menjadi 57

Daunnya menjadi 99, lalu $g(99, 46) = 43$, dan $g(90, 43) = 13$. Akar tidak cocok, sehingga ditolak.

!!! tip "Perhatikan"
    Urutan penting: $g(a, b)$ tidak sama dengan $g(b, a)$. Karena itu bukti menyebut apakah saudara ada di kiri atau kanan.

## Penjelasan

**$g(a, b)$ dibaca:** tiga kali yang kiri, tambah yang kanan, ambil dua digit terakhir.

**Coba sendiri:** ubah data 12 menjadi 13. Daunnya menjadi 91, simpul kiri $(3 \times 91 + 38) \bmod 100 = 11$, dan akar $(33 + 22) = 55$. Akar berubah dari 92, sehingga perubahan ketahuan.

Untuk membuktikan 56, data 12 dan 34 tidak perlu ditunjukkan; cukup ringkasan keduanya, yaitu 90.

Berikutnya: [Bukti Keanggotaan](bukti.md).
