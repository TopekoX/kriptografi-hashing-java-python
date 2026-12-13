# ShiftRows dan MixColumns

!!! tip "Bahasa sederhananya"
    SubBytes hanya mengganti byte di tempatnya. Dua langkah ini yang **menyebarkan** pengaruh satu byte ke seluruh kotak.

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

## Penjelasan

**ShiftRows, contoh** pada kotak huruf:

| Baris | Sebelum | Sesudah |
|---|---|---|
| 0 | A E I M | A E I M |
| 1 | B F J N | F J N B |
| 2 | C G K O | K O C G |
| 3 | D H L P | P D H L |

Kolom pertama kini berisi `A F K P`, yang berasal dari empat kolom berbeda.

**MixColumns** mengambil satu kolom (4 byte) dan menghasilkan 4 byte baru, masing-masing gabungan dari keempatnya. Mengubah satu byte masukan mengubah **keempat** keluaran.

Jadi setelah ronde pertama satu perubahan sampai ke 4 byte, dan setelah ronde kedua sampai ke 16 byte.

Berikutnya: [AddRoundKey dan Ekspansi Kunci](kunci.md).
