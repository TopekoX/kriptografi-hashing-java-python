# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    Halaman ini mempraktikkan Caesar cipher dengan tangan, satu huruf demi satu huruf, seperti yang nanti dikerjakan program.

Kita enkripsi pesan `SAYA SUKA KOPI` dengan kunci **3**, memakai alfabet 26 huruf. Spasi tidak ada di alfabet, jadi dibiarkan.

## Enkripsi

| Huruf | $x$ | $(x + 3) \bmod 26$ | Hasil |
|---|---:|---:|---|
| S | 18 | 21 | V |
| A | 0 | 3 | D |
| Y | 24 | 1 | B |
| A | 0 | 3 | D |

Lakukan hal yang sama untuk dua kata berikutnya:

```text
Plaintext : SAYA SUKA KOPI
Ciphertext: VDBD VXND NRSL
```

Perhatikan huruf Y: $24 + 3 = 27$ melewati ujung alfabet, sehingga berputar menjadi 1, yaitu B.

## Dekripsi

Kita harus memakai **kunci yang sama**. Kunci yang berbeda tidak akan mengembalikan pesan asli.

| Huruf | $x$ | $(x - 3) \bmod 26$ | Hasil |
|---|---:|---:|---|
| V | 21 | 18 | S |
| D | 3 | 0 | A |
| B | 1 | 24 | Y |
| D | 3 | 0 | A |

## Seberapa amankah?

Caesar cipher **sangat mudah dipecahkan**. Hanya ada 25 kunci berguna untuk alfabet 26 huruf, sehingga semuanya bisa dicoba. Selain itu, huruf yang sama selalu berubah menjadi huruf yang sama, sehingga polanya terlihat.

## Penjelasan

**Cara membaca tabel**, ambil baris pertama:

1. Huruf asli `S` adalah huruf ke-18 (hitungan dimulai dari A = 0).
2. Tambahkan kunci: $18 + 3 = 21$.
3. $21 \bmod 26$ tetap 21, karena masih di bawah 26.
4. Huruf nomor 21 adalah `V`.

Huruf `Y` berbeda: $24 + 3 = 27$. Nomor 27 tidak ada, sehingga dikurangi 26 menjadi 1, yaitu `B`.

**Coba sendiri:** enkripsi kata `IBU` dengan kunci 3. Jawabannya `LEX`. Lalu geser mundur 3 dan pastikan Anda mendapat `IBU` kembali.

Berikutnya: [Kuis](kuis.md).
