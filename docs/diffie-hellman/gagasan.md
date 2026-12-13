# Gagasan Dasar

!!! tip "Bahasa sederhananya"
    Diffie-Hellman membuat dua orang memiliki **rahasia yang sama** hanya dengan bertukar pesan yang boleh didengar siapa saja.

Bayangkan mencampur cat. Mencampur dua warna itu mudah; **memisahkannya** kembali sangat sulit.

![Analogi campuran warna pada Diffie-Hellman](../assets/images/dh-warna.svg)

1. Alice dan Bob menyepakati satu warna umum secara terbuka.
2. Masing-masing menambahkan warna rahasianya, lalu menukar hasil campurannya.
3. Masing-masing menambahkan lagi warna rahasianya ke campuran yang diterima.

Keduanya mendapat warna yang sama, padahal warna rahasia tidak pernah dikirim.

Pada Diffie-Hellman, "mencampur" adalah **pangkat modular**, dan "memisahkan" adalah [logaritma diskret](../aritmetika-modular/logaritma-diskret.md).

## Penjelasan

**Ikuti warnanya.** Misalkan warna umum kuning.

| | Alice | Bob |
|---|---|---|
| Warna rahasia | Merah | Biru |
| Dikirim terbuka | Kuning + merah | Kuning + biru |
| Ditambah rahasia sendiri | (kuning + biru) + merah | (kuning + merah) + biru |

Kedua hasil akhir berisi tiga warna yang sama. Penyadap hanya melihat campuran dua warna, dan tidak bisa memisahkannya untuk mendapat merah atau biru.

Perhatikan bahwa yang dihasilkan adalah **kunci**, bukan pesan. Kunci itu kemudian dipakai untuk enkripsi simetris.

Berikutnya: [Algoritma](algoritma.md).
