# Menyerang Logaritma Diskret

!!! tip "Bahasa sederhananya"
    Penyadap bisa menang jika berhasil menebak salah satu angka rahasia. Ini hanya mungkin bila angkanya terlalu kecil atau parameternya dipilih buruk.

Penyadap mengetahui $p$, $g$, $A = g^a \bmod p$, dan $B = g^b \bmod p$. Jika ia berhasil mencari $a$, rahasia bersama langsung diperoleh:

$$
K = B^a \bmod p
$$

Mencari $a$ adalah soal [logaritma diskret](../aritmetika-modular/logaritma-diskret.md).

| Kondisi parameter | Akibat |
|---|---|
| $p$ kecil | Brute force atau baby-step giant-step berhasil |
| $p - 1$ hanya berfaktor kecil | Serangan Pohlig-Hellman memecah soal menjadi soal-soal kecil |
| $p$ sekitar 512 bit | Sudah bisa dipecahkan |
| *Safe prime* 2048 bit atau lebih | Tidak ada cara praktis yang diketahui |

!!! note "Logjam (2015)"
    Peneliti menunjukkan bahwa banyak server masih menerima parameter 512 bit, dan penyerang bisa memaksa koneksi memakainya.

## Penjelasan

**Pada contoh kecil** ($p = 23$, $g = 5$, $A = 8$), penyadap mencoba $5^1, 5^2, 5^3, \dots$ sampai mendapat sisa 8, yaitu pada pangkat 6. Selesai, lalu $K = 19^6 \bmod 23 = 2$.

**Arti istilah dalam tabel:**

- *Baby-step giant-step*: cara pintar yang melompat-lompat, menukar memori dengan waktu.
- *Safe prime*: prima $p$ yang $(p-1)/2$-nya juga prima, sehingga tidak ada jalan pintas lewat faktor kecil.

Untuk pemula: jangan membuat parameter sendiri, pakai kelompok baku atau kurva eliptik dari pustaka.

Berikutnya: [Man in the Middle](mitm.md).
