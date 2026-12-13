# ShiftRows dan MixColumns

## ShiftRows

Baris ke-$r$ digeser melingkar ke kiri sebanyak $r$ byte.

![ShiftRows menggeser baris state](../assets/images/aes-shiftrows.svg)

Akibatnya setiap kolom kini berisi byte dari empat kolom berbeda.

## MixColumns

Setiap kolom dikalikan dengan matriks tetap:

$$
\begin{bmatrix} 2 & 3 & 1 & 1 \\ 1 & 2 & 3 & 1 \\ 1 & 1 & 2 & 3 \\ 3 & 1 & 1 & 2 \end{bmatrix}
\begin{bmatrix} s_0 \\ s_1 \\ s_2 \\ s_3 \end{bmatrix}
$$

Perkaliannya bukan perkalian biasa, melainkan di **GF(2⁸)**:

- **tambah** = XOR,
- **kali 2** = geser kiri 1 bit; jika melewati 8 bit, XOR dengan `1B`,
- **kali 3** = (kali 2) XOR nilai asli.

Contoh: kolom `DB 13 53 45` menjadi `8E 4D A1 BC`.

Gabungan ShiftRows dan MixColumns membuat perubahan **satu byte** menyebar ke seluruh 16 byte setelah dua ronde.

Berikutnya: [AddRoundKey dan Ekspansi Kunci](kunci.md).
