# Dekripsi

!!! tip "Bahasa sederhananya"
    Untuk membuka pesan DES tidak diperlukan mesin baru. Mesin yang sama dipakai, hanya subkuncinya dimasukkan **terbalik**: dari ke-16 sampai ke-1.

Dekripsi DES memakai **algoritma yang sama**. Bedanya hanya urutan subkunci:

| | Ronde 1 | Ronde 2 | ... | Ronde 16 |
|---|---|---|---|---|
| Enkripsi | $K_1$ | $K_2$ | ... | $K_{16}$ |
| Dekripsi | $K_{16}$ | $K_{15}$ | ... | $K_1$ |

## Mengapa bisa?

XOR dengan nilai yang sama dua kali menghilangkannya. Karena $L_i = R_{i-1}$:

$$
R_i \oplus f(L_i, K_i) = L_{i-1} \oplus f(R_{i-1}, K_i) \oplus f(R_{i-1}, K_i) = L_{i-1}
$$

Ronde bisa "diputar mundur" tanpa pernah membalik fungsi $f$. Pertukaran paruh di akhir membuat urutan masuknya pas untuk dekripsi.

## Penjelasan

**Sifat XOR yang membuatnya bekerja:** meng-XOR dua kali dengan angka yang sama mengembalikan nilai awal.

```text
  1010        nilai asli
⊕ 0110        campuran
= 1100        teracak
⊕ 0110        campuran yang sama
= 1010        kembali
```

Tiap ronde enkripsi meng-XOR separuh data dengan hasil $f$. Dekripsi meng-XOR lagi dengan hasil $f$ yang sama, dimulai dari ronde terakhir. Seperti melepas sepatu lalu kaus kaki: urutannya kebalikan dari saat memakai.

Berikutnya: [Mode Operasi dan Padding](mode-padding.md).
