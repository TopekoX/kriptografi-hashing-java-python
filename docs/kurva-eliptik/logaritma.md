# Logaritma Diskret pada Kurva

!!! tip "Bahasa sederhananya"
    Menghitung $kP$ mudah; menebak $k$ dari hasilnya sangat sulit. Itulah dasar kunci ECC.

| Arah | Diketahui | Dicari | Kesulitan |
|---|---|---|---|
| Maju | $k$ dan $P$ | $Q = kP$ | Mudah (double-and-add) |
| Balik | $P$ dan $Q$ | $k$ | Sangat sulit |

Arah balik disebut **masalah logaritma diskret kurva eliptik** (ECDLP). Inilah fungsi satu arah pada ECC.

Pada kurva yang baik, cara umum terbaik butuh sekitar $\sqrt{n}$ langkah. Untuk $n$ 256 bit, itu sekitar $2^{128}$.

Akibatnya, pasangan kunci ECC adalah:

- **kunci privat**: bilangan acak $d$ antara 1 dan $n-1$;
- **kunci publik**: titik $Q = dG$.

## Penjelasan

**Analogi bola biliar:** Anda memukul bola dari titik $P$ dan ia memantul $k$ kali sampai berhenti di $Q$. Orang lain melihat posisi awal dan akhir, tetapi tidak tahu berapa pantulannya.

**Pasangan kunci:**

| | Isi | Disimpan |
|---|---|---|
| Privat | Angka $d$ | Rahasia |
| Publik | Titik $Q = dG$ | Disebar |

Perhatikan jenisnya berbeda: kunci privat berupa **angka**, kunci publik berupa **titik** $(x, y)$.

Berikutnya: [ECDH](ecdh.md).
