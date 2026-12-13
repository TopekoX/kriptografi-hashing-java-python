# Transposisi Kolom

!!! tip "Bahasa sederhananya"
    Pesan ditulis ke dalam tabel **mendatar**, lalu disalin **menurun** dengan urutan kolom yang dirahasiakan.

Pesan ditulis baris demi baris di bawah kata kunci, lalu dibaca **kolom demi kolom** menurut urutan abjad huruf kunci.

## Contoh dengan kunci KUNCI

| K (3) | U (5) | N (4) | C (1) | I (2) |
|---|---|---|---|---|
| S | E | R | A | N |
| G | ␣ | B | E | N |
| T | E | N | G | ␣ |
| S | A | A | T | ␣ |
| F | A | J | A | R |

Angka dalam kurung adalah urutan bacanya; ␣ berarti spasi.

```text
AEGTA NN␣␣R SGTSF RBNAJ E␣EAA
```

Semua huruf asli masih ada, hanya pindah tempat. Karena itu frekuensi hurufnya sama persis dengan teks asli, sebuah petunjuk bagi penyerang bahwa yang dipakai transposisi.

## Digabung

Substitusi menyamarkan **huruf**, transposisi menyebarkan **posisi**. Digabung berulang kali, keduanya menghasilkan [confusion dan diffusion](../memecahkan-aes/confusion-diffusion.md) yang menjadi dasar cipher modern.

## Penjelasan

**Contoh kecil**, pesan `ABCDEF`, kunci `BAC`:

| B (2) | A (1) | C (3) |
|---|---|---|
| A | B | C |
| D | E | F |

Huruf kunci diurutkan menurut abjad: A dulu, lalu B, lalu C. Maka kolom dibaca: kolom A (`BE`), kolom B (`AD`), kolom C (`CF`). Ciphertext: `BEADCF`.

**Membukanya:** penerima tahu kuncinya, sehingga tahu kolom mana yang diisi lebih dulu. Ia mengisi tabel menurun sesuai urutan itu, lalu membacanya mendatar.

Berikutnya: [Menggabungkan Keduanya](gabungan.md).
