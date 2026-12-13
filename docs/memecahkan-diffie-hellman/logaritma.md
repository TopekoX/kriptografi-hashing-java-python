# Menyerang Logaritma Diskret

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

Berikutnya: [Man in the Middle](mitm.md).
