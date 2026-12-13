# Menggabungkan Keduanya

!!! tip "Bahasa sederhananya"
    Dua pengacak sederhana dipakai berurutan: **tukar huruf**, lalu **acak posisi**. Hasilnya jauh lebih sulit ditebak daripada salah satunya.

Pesan `BELAJAR SANDI`: substitusi dengan kata kunci `KOPI`, lalu transposisi dengan kunci `BUKU`.

## Langkah 1: substitusi

Alfabet sandinya `KOPIABCDEFGHJLMNQRSTUVWXYZ`.

| Asal | B | E | L | A | J | A | R | ␣ | S | A | N | D | I |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Hasil | O | A | H | K | F | K | R | ␣ | S | K | L | I | E |

## Langkah 2: transposisi

| B (1) | U (3) | K (2) | U (4) |
|---|---|---|---|
| O | A | H | K |
| F | K | R | ␣ |
| S | K | L | I |
| E | | | |

Huruf kunci yang sama (`U`) dibaca dari kiri ke kanan. Kolom dibaca menurut nomornya:

```text
OFSE  HRL  AKK  K␣I   →   OFSEHRLAKKK␣I
```

## Membukanya

Urutannya dibalik: buka transposisi dulu, baru substitusi.

## Mengapa lebih kuat?

Substitusi saja menyisakan **pola pasangan huruf**. Transposisi memisahkan huruf yang tadinya berdampingan, sehingga pola itu hilang. Cipher modern mengulang pasangan operasi ini berkali-kali (**ronde**), dan tiap ronde memakai subkunci berbeda.

!!! note
    Mengulang substitusi dengan substitusi saja tidak menambah kekuatan: hasilnya tetap satu substitusi. Yang membuat kuat adalah **selang-seling** dua jenis operasi.

## Penjelasan

**Mengapa harus dua-duanya?** Perhatikan kelemahan masing-masing:

| Hanya | Yang masih terlihat penyerang |
|---|---|
| Substitusi | Huruf yang berdampingan tetap berdampingan |
| Transposisi | Huruf aslinya masih ada semua |
| Keduanya | Dua petunjuk itu sama-sama rusak |

**Urutan membuka** selalu kebalikan urutan mengunci. Yang terakhir dikerjakan, pertama dibuka.

Kata **ronde** berarti satu kali putaran "tukar lalu acak". DES dan AES pada dasarnya mengulang resep ini belasan kali dengan bit, bukan huruf.

Berikutnya: [Cara Memecahkannya](serangan.md).
