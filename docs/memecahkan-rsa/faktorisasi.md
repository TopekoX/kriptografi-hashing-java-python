# Serangan Faktorisasi

!!! tip "Bahasa sederhananya"
    Untuk membongkar RSA, penyerang harus menemukan **dua prima penyusun $n$**. Begitu ketemu, semua rahasia ikut terbuka.

Penyadap mengetahui kunci publik $(e, n)$ dan ciphertext $c$. Yang dicari adalah $d$:

```mermaid
flowchart LR
    A["n (publik)"] -->|"faktorkan: SULIT"| B["p dan q"]
    B -->|mudah| C["φ = (p−1)(q−1)"]
    C -->|mudah| D["d = invers e"]
    D -->|mudah| E["pesan terbuka"]
```

Hanya langkah pertama yang sulit. Begitu $p$ dan $q$ diketahui, sisanya selesai dalam sekejap.

## Mengapa harus prima besar?

Bilangan yang punya faktor kecil mudah difaktorkan: cukup coba bagi dengan 2, 3, 5, dan seterusnya. Dengan memilih $n = p \cdot q$ dari **dua prima besar** yang ukurannya seimbang, tidak ada faktor kecil yang bisa ditemukan.

## Pollard rho

Jauh lebih cepat daripada coba bagi. Algoritma ini membuat deret $x \to x^2 + c \bmod n$ lalu mencari dua nilai yang "bertabrakan" terhadap $p$, meskipun $p$ belum diketahui. FPB dari selisihnya menghasilkan $p$.

Perkiraan langkahnya sekitar $\sqrt{p}$:

| Ukuran prima | Langkah pada percobaan |
|---|---|
| 16 bit | 332 |
| 24 bit | 2.356 |
| 32 bit | 40.631 |
| 40 bit | 900.880 |
| 1024 bit | sekitar $2^{512}$, mustahil |

Setiap tambahan 8 bit membuat pekerjaan bertambah belasan kali lipat.

## Penjelasan

**Pada kunci contoh** ($n = 2773$, $e = 17$), penyerang mencoba membagi: 2773 habis dibagi 47, menghasilkan 59. Lalu ia menghitung $46 \times 58 = 2668$ dan mencari invers 17, mendapat $d = 157$. Persis kunci privat pemilik.

**Membaca tabel Pollard rho:** angka "bit" adalah panjang prima, "langkah" adalah kerja yang dibutuhkan. Prima 40 bit masih selesai sekejap di laptop. Prima 1024 bit membutuhkan kerja yang tidak akan selesai.

Jadi keamanan RSA bergantung pada **ukuran**, bukan kerahasiaan caranya.

Berikutnya: [Prima Berdekatan](fermat.md).
