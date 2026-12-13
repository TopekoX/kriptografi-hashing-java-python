# Prima dan Akar Primitif

## Mengapa akar primitif?

$g$ disebut **akar primitif** dari $p$ jika pangkat-pangkatnya menghasilkan semua angka $1$ sampai $p-1$. Lihat modulus 11:

| $g$ | $g^1, g^2, \dots, g^{10} \bmod 11$ | Nilai berbeda |
|---:|---|---:|
| 8 | 8, 9, 6, 4, 10, 3, 2, 5, 7, 1 | 10 |
| 10 | 10, 1, 10, 1, 10, 1, 10, 1, 10, 1 | 2 |

Dengan $g = 10$, rahasia bersama hanya punya dua kemungkinan. Sangat mudah ditebak.

## Mengapa prima besar?

Semakin besar $p$, semakin banyak kemungkinan dan semakin sulit logaritma diskretnya. Jika $p - 1$ hanya punya faktor-faktor kecil, soal bisa dipecah menjadi soal kecil lalu digabung dengan *Chinese remainder theorem* (serangan Pohlig-Hellman).

## Yang dipakai dalam praktik

Parameter nyata tidak dibuat sendiri, melainkan memakai **grup standar**:

- $p$ adalah **safe prime**: $p = 2q + 1$ dengan $q$ juga prima.
- $g$ (sering 2) **tidak harus** akar primitif. Cukup ia membangkitkan kelompok besar berukuran prima $q$.

Kelompok berukuran prima lebih aman daripada akar primitif penuh, karena tidak membocorkan informasi apakah pangkat rahasianya genap atau ganjil. Nilai $g$ juga tidak perlu besar.

Berikutnya: [Kuis](kuis.md).
