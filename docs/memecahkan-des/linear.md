# Kriptanalisis Linear

Serangan ini memanfaatkan **struktur dalam** DES. Diperkenalkan Mitsuru Matsui (1993).

## Sasarannya: S-box

Permutasi, ekspansi, dan XOR bersifat **linear**: mudah ditulis sebagai persamaan XOR. Satu-satunya bagian non-linear adalah [S-box](../des/fungsi-ronde.md).

## Idenya

Cari persamaan linear yang menghubungkan bit masukan dan keluaran S-box, yang benar **lebih sering atau lebih jarang** daripada separuh waktu.

Untuk S-box yang ideal, sembarang persamaan seperti itu benar pada 32 dari 64 masukan. Pada S-box ke-5:

```text
bit ke-2 masukan = XOR keempat bit keluaran
```

hanya benar pada **12 dari 64** masukan. Penyimpangan ini disebut **bias**:

$$
\frac{12}{64} - \frac{1}{2} = -\frac{20}{64}
$$

## Dari bias ke kunci

Persamaan dari beberapa ronde digabungkan menjadi persamaan yang melibatkan bit plaintext, ciphertext, dan kunci. Biasnya menjadi sangat kecil, sehingga butuh banyak sekali sampel untuk melihatnya.

Untuk DES 16 ronde dibutuhkan sekitar $2^{43}$ pasangan **plaintext dan ciphertext yang diketahui**. Perhitungannya lebih ringan daripada brute force, tetapi mengumpulkan data sebanyak itu tidak praktis.

Berikutnya: [Kriptanalisis Diferensial](diferensial.md).
