# Masalah Kriptografi Simetris

[AES](../aes/index.md) sangat kuat, tetapi ada tiga hal yang tidak bisa diselesaikannya sendiri.

## 1. Pertukaran kunci

Alice dan Bob harus memiliki kunci yang sama **sebelum** bisa berkomunikasi dengan aman. Jika kunci dikirim lewat jaringan yang disadap, penyadapnya ikut memilikinya.

## 2. Jumlah kunci

Jika $n$ orang ingin saling berkirim pesan secara pribadi, setiap **pasangan** butuh kunci sendiri:

$$
\frac{n(n-1)}{2}
$$

Dengan pasangan kunci publik dan privat, cukup $2n$ kunci.

| Orang | Simetris | Asimetris |
|---:|---:|---:|
| 10 | 45 | 20 |
| 1.000 | 499.500 | 2.000 |
| 1.000.000 | sekitar 500 miliar | 2.000.000 |

Kunci simetris tumbuh secara **kuadratik**, kunci asimetris secara **linear**.

## 3. Bukti pengirim

Karena Alice dan Bob memegang kunci yang sama, Bob tidak bisa membuktikan kepada orang lain bahwa sebuah pesan dibuat Alice; Bob sendiri pun bisa membuatnya. Kriptografi asimetris menyediakan **tanda tangan digital** untuk ini.

![Kunci bersama tidak bisa membuktikan pengirim, tanda tangan digital bisa](../assets/images/bukti-pengirim.svg)

### Mengapa harus asimetris?

Misalkan Alice mengirim pesan **"Transfer Rp1.000.000 ke Carol"**. Belakangan Alice menyangkal pernah mengirimnya, dan Bob harus membuktikannya kepada pihak ketiga, misalnya hakim.

**Gambar bagian atas (simetris).** Bob menunjukkan pesan beserta kodenya. Untuk memeriksa kode itu, hakim harus diberi kunci K, dan hasilnya memang cocok. Tetapi itu hanya membuktikan bahwa pembuatnya **memegang K**, padahal pemegang K ada **dua orang**:

- Alice bisa berkilah, "Bob sendiri yang membuat pesan itu."
- Bob tidak punya cara untuk membantahnya, karena ia memang **mampu** membuatnya.

Kode tersebut cukup untuk meyakinkan Bob bahwa pesan datang dari Alice dan tidak diubah di jalan (selama Bob tahu bukan dirinya yang membuat). Namun, ia tidak bisa meyakinkan orang lain. Selain itu, setelah hakim menerima K, ia pun bisa membuat pesan palsu.

**Gambar bagian bawah (asimetris).** Tugas **membuat** dan **memeriksa** tanda tangan dipisahkan:

| Kemampuan | Kunci yang dibutuhkan | Pemegangnya |
|---|---|---|
| Membuat tanda tangan | Privat Alice | Hanya Alice |
| Memeriksa tanda tangan | Publik Alice | Siapa saja |

- Tanda tangan yang lolos pemeriksaan hanya bisa dibuat dengan kunci privat Alice. Bob dan hakim tidak memilikinya, jadi Alice sulit menyangkal.
- Hakim cukup memakai kunci publik. Tidak ada rahasia yang harus diserahkan.
- Jika satu huruf pesan diubah, misalnya jumlah uangnya, pemeriksaan **gagal**.

Sifat "pengirim tidak bisa menyangkal" ini disebut ***non-repudiation***. Kriptografi simetris tidak bisa menyediakannya, karena sumber masalahnya adalah kunci yang **dipegang berdua**, bukan kekuatan algoritmanya. AES sekuat apa pun tidak mengubah hal itu.

!!! note
    Alice masih bisa mengaku kunci privatnya dicuri. Karena itu kunci privat harus dijaga, dan dalam praktik kunci publik diikat ke identitas pemiliknya lewat **sertifikat**.

Berikutnya: [Kunci Publik dan Privat](kunci-publik.md).
