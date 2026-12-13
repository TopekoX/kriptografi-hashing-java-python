# Cara Memecahkannya

!!! tip "Bahasa sederhananya"
    Cipher lama dipecahkan dengan **mengamati kebiasaan bahasa**: huruf yang sering muncul dan pola kata.

## Substitusi monoalfabet

1. Hitung [frekuensi](../memecahkan-caesar/analisis-frekuensi.md) tiap huruf ciphertext.
2. Huruf tersering kemungkinan pengganti spasi, A, atau N (untuk teks Indonesia).
3. Cari pola kata pendek, misalnya kata tiga huruf yang sering muncul bisa jadi `DAN`.
4. Tebak, periksa apakah kata lain menjadi masuk akal, lalu perbaiki.

Makin panjang ciphertext, makin mudah.

## Pola kata

Substitusi tidak mengubah **pola huruf berulang**. Kata berpola `1-2-3-2-4-5` (huruf ke-2 sama dengan ke-4) tetap berpola sama setelah disandikan. Penyerang cukup mencari kata di [kamus](../deteksi-bahasa/index.md) dengan pola itu.

## Transposisi kolom

1. Frekuensi huruf sama dengan bahasa asli, tanda bahwa ini transposisi.
2. Coba berbagai jumlah kolom.
3. Susun kolom sampai pasangan huruf yang wajar muncul, misalnya `NG`.

Untuk kunci pendek, semua urutan bisa dicoba: 5 kolom hanya $5! = 120$ kemungkinan.

## Pelajaran

| Kelemahan | Obatnya pada cipher modern |
|---|---|
| Pola huruf bertahan | Substitusi atas blok besar, bukan per huruf |
| Huruf asli masih terlihat | Selalu digabung dengan substitusi |
| Satu perubahan hanya berdampak lokal | Banyak ronde agar menyebar |

## Penjelasan

**Contoh pola kata.** Ciphertext `XQXQ` punya pola huruf 1-2-1-2. Kata Indonesia berpola itu antara lain `KIKI` atau `MAMA`, bukan `BUKU` (polanya 1-2-3-2). Tanpa tahu kunci, pilihan sudah menyempit.

**Cara kerja penyerang mirip mengisi teka-teki silang:**

1. Tebak beberapa huruf dari frekuensinya.
2. Lihat apakah kata lain mulai terbentuk.
3. Jika jadi aneh, batalkan tebakan dan coba yang lain.

Tabel pelajaran di akhir halaman menunjukkan bagaimana cipher modern menutup tiap celah tersebut.

Berikutnya: [Kuis](kuis.md).
