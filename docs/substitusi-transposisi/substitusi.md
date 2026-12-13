# Substitusi Monoalfabet

!!! tip "Bahasa sederhananya"
    Buat "kamus sandi": tiap huruf punya satu huruf pengganti. Kamus itulah kuncinya.

Setiap huruf diganti satu huruf lain secara tetap. Kuncinya adalah **urutan alfabet pengganti**.

## Kunci dari kata kunci

Tulis huruf kata kunci tanpa pengulangan, lalu sisa abjad. Untuk `RAHASIA`:

```text
Asal  : A B C D E F G H I J K L M N O P Q R S T U V W X Y Z
Sandi : R A H S I B C D E F G J K L M N O P Q T U V W X Y Z
```

`SERANG` menjadi `QIPRLC`. Spasi tidak diubah.

Perhatikan huruf T sampai Z tidak berubah. Itu kelemahan cara membuat kunci ini; alfabet yang diacak penuh lebih baik.

## Ruang kunci besar, tetapi tetap lemah

Ada $26! \approx 4 \times 10^{26}$ susunan, kira-kira setara kunci 88 bit. [Brute force](../memecahkan-caesar/brute-force.md) tidak praktis.

Namun huruf yang sering muncul pada plaintext tetap sering muncul pada ciphertext, sehingga [analisis frekuensi](../memecahkan-caesar/analisis-frekuensi.md) memecahkannya.

!!! note "Pelajaran penting"
    Ruang kunci besar itu **perlu**, tetapi **tidak cukup**.

## Penjelasan

**Cara membuat kamus dari kata `KOPI`:**

1. Tulis huruf kata kunci, buang yang kembar: `K O P I`.
2. Lanjutkan dengan huruf alfabet yang belum dipakai: `A B C D E F G H J ...`
3. Jajarkan di bawah alfabet biasa.

```text
Asal  : A B C D E ...
Sandi : K O P I A ...
```

Jadi `A` menjadi `K`, `B` menjadi `O`, dan seterusnya. Untuk membuka, baca kamus dari bawah ke atas.

**Istilah $26!$** (dibaca "26 faktorial") adalah $26 \times 25 \times \dots \times 1$: ada 26 pilihan pengganti untuk A, lalu 25 untuk B, dan seterusnya.

Berikutnya: [Transposisi Kolom](transposisi.md).
