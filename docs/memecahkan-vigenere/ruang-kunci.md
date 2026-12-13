# Mempersempit Ruang Kunci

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

Berikutnya: [Implementasi Python](implementasi-python.md).
