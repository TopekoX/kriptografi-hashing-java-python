# Gagasan Dasar

Bayangkan mencampur cat. Mencampur dua warna itu mudah; **memisahkannya** kembali sangat sulit.

![Analogi campuran warna pada Diffie-Hellman](../assets/images/dh-warna.svg)

1. Alice dan Bob menyepakati satu warna umum secara terbuka.
2. Masing-masing menambahkan warna rahasianya, lalu menukar hasil campurannya.
3. Masing-masing menambahkan lagi warna rahasianya ke campuran yang diterima.

Keduanya mendapat warna yang sama, padahal warna rahasia tidak pernah dikirim.

Pada Diffie-Hellman, "mencampur" adalah **pangkat modular**, dan "memisahkan" adalah [logaritma diskret](../aritmetika-modular/logaritma-diskret.md).

Berikutnya: [Algoritma](algoritma.md).
