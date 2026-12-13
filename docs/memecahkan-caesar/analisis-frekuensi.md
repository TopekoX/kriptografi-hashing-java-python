# Apa itu Analisis Frekuensi?

Brute force mencoba semua kunci. **Analisis frekuensi** lebih cerdik: ia **menghitung** kuncinya dari pola huruf.

## Huruf tidak muncul sama rata

Dalam setiap bahasa, ada huruf yang jauh lebih sering muncul:

- teks **bahasa Indonesia**: huruf A sangat dominan, disusul huruf seperti N, I, dan E;
- teks **bahasa Inggris**: huruf E paling sering, disusul huruf seperti T, A, O, dan I;
- jika spasi ikut dihitung, spasi juga sangat sering muncul (pada teks Inggris biasanya paling sering).

Caesar cipher hanya **menggeser** huruf, sehingga pola itu ikut tergeser tetapi tidak hilang.

![Frekuensi huruf teks asli dan ciphertext](../assets/images/frekuensi-huruf.svg)

## Langkah-langkah

1. Hitung frekuensi setiap karakter pada ciphertext.
2. Ambil karakter yang paling sering muncul.
3. Perkirakan karakter aslinya, misalnya A untuk bahasa Indonesia.
4. Hitung jaraknya. Itulah perkiraan kunci.

$$
k = (\text{indeks}(\text{teratas di ciphertext}) - \text{indeks}(\text{perkiraan asli})) \bmod n
$$

Contoh dengan alfabet 27 karakter: karakter teratas adalah D (indeks 4) dan diperkirakan berasal dari A (indeks 1), sehingga $k = (4 - 1) \bmod 27 = 3$.

## Kebocoran informasi

Ciphertext ternyata masih menyimpan petunjuk tentang pesan aslinya. Ini disebut **kebocoran informasi** (*information leakage*). Cipher yang baik menghasilkan ciphertext yang tidak menunjukkan pola apa pun. Contoh ekstremnya adalah **One-Time Pad**, yang memakai kunci acak sepanjang pesan dan hanya sekali pakai.

Berikutnya: [Menghitung Frekuensi di Python](frekuensi-python.md).
