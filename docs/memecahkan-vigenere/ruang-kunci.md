# Mempersempit Ruang Kunci

!!! tip "Bahasa sederhananya"
    Analisis frekuensi tidak selalu memberi satu jawaban pasti per huruf kunci, melainkan beberapa **calon**. Halaman ini menggabungkan calon-calon itu lalu mengujinya.

Sekarang tiap posisi hanya punya beberapa kandidat. Jumlah kombinasinya adalah hasil kali banyaknya kandidat.

Misalnya kandidat per posisi berjumlah 3, 2, 1, 2, dan 3:

$$
3 \times 2 \times 1 \times 2 \times 3 = 36
$$

Cukup 36 kunci yang perlu dicoba, bukan $26^5 = 11.881.376$. Setiap hasil dekripsi dinilai dengan [detektor bahasa](../deteksi-bahasa/index.md).

## Artinya bagi keamanan

Ruang kunci yang tampak besar menyusut drastis karena ciphertext membocorkan informasi. Itulah sebabnya dibutuhkan cipher yang lebih kuat, seperti DES lalu **AES**.

## Kapan metode ini gagal?

- Ciphertext terlalu pendek, sehingga tidak ada pengulangan atau sebarannya tidak mewakili.
- Kunci sangat panjang dibanding pesan.
- Kunci acak sepanjang pesan dan sekali pakai (**One-Time Pad**): tidak ada pola sama sekali.

## Penjelasan

**Mengapa dikalikan, bukan dijumlahkan?** Setiap calon huruf pertama bisa dipasangkan dengan setiap calon huruf kedua. Jika huruf pertama punya 3 calon dan huruf kedua 2 calon, ada $3 \times 2 = 6$ pasangan.

Analogi: 3 kemeja dan 2 celana menghasilkan 6 setelan.

Program lalu membuka pesan dengan ke-36 kunci itu dan memberi **nilai** pada tiap hasil: berapa banyak katanya yang dikenal. Kunci dengan nilai tertinggi hampir pasti benar.

Berikutnya: [Implementasi Python](implementasi-python.md).
