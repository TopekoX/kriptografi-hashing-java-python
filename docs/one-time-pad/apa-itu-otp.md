# Apa itu One-Time Pad?

[Vigenère](../vigenere-cipher/index.md) bisa dipecahkan karena kuncinya **berulang**. Bagaimana jika kunci dibuat **sepanjang pesan**?

Itu belum cukup. Jika kuncinya teks biasa, misalnya kutipan buku, pola bahasanya ikut bocor ke ciphertext. Kuncinya juga harus **benar-benar acak**. Gagasan inilah One-Time Pad. Frank Miller menguraikannya pada 1882, lalu Gilbert Vernam dan Joseph Mauborgne mengembangkannya kembali sekitar 1917–1919.

| Cipher | Kunci | Kebocoran pola |
|---|---|---|
| Caesar | Satu angka | Besar |
| Vigenère | Satu kata, diulang | Ada, lewat pengulangan |
| One-Time Pad | Acak, sepanjang pesan | Tidak ada |

## Syarat

1. Kunci **benar-benar acak**.
2. Panjang kunci **sama dengan** panjang pesan (atau lebih).
3. Kunci dipakai **satu kali saja**.
4. Kunci **dirahasiakan** dan hanya dimiliki pengirim serta penerima.

Jika semua terpenuhi, ciphertext tidak mengungkap apa pun tentang isi pesan selain panjangnya. Claude Shannon membuktikannya dan menyebutnya ***perfect secrecy*** (kerahasiaan sempurna).

## Bahaya memakai kunci dua kali

Jika dua pesan $P_1$ dan $P_2$ dienkripsi dengan kunci $K$ yang sama (dengan XOR):

$$
C_1 \oplus C_2 = (P_1 \oplus K) \oplus (P_2 \oplus K) = P_1 \oplus P_2
$$

Kuncinya **hilang dari persamaan**, dan penyerang tinggal mengurai dua pesan yang saling tumpang tindih.

Berikutnya: [Operasi XOR](xor.md).
