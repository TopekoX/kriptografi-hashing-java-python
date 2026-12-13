# Mencari Huruf Kunci

Dengan panjang kunci $n$, ambil setiap huruf ke-$n$. Semua huruf dalam satu kelompok dienkripsi oleh **huruf kunci yang sama**.

![Ciphertext dibagi menjadi lima kelompok](../assets/images/kasiski-kelompok.svg)

## Menguji setiap huruf kunci

Untuk tiap kelompok:

1. Dekripsi dengan huruf A, lalu B, C, dan seterusnya.
2. Bandingkan sebaran huruf hasilnya dengan sebaran huruf bahasa yang dipakai.
3. Huruf kunci yang hasilnya **paling mirip** adalah kandidat terbaik.

!!! tip "Jangan hanya melihat satu huruf teratas"
    Satu kelompok hanya berisi sebagian kecil pesan, jadi huruf tersering bisa meleset. Menilai **seluruh** sebaran jauh lebih tahan.

Program kita memberi setiap karakter nilai berdasarkan seberapa sering ia muncul dalam teks bahasa Indonesia, lalu menjumlahkannya:

$$
\text{nilai}(k) = \sum_{c \,\in\, D_k(\text{kelompok})} \log p(c)
$$

$p(c)$ adalah peluang karakter $c$ pada teks acuan. Makin besar (makin dekat ke nol) nilainya, makin wajar teksnya.

Untuk tiap posisi kita simpan **dua** kandidat teratas.

Berikutnya: [Mempersempit Ruang Kunci](ruang-kunci.md).
