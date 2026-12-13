# Batas Perlindungan

!!! tip "Bahasa sederhananya"
    Enkripsi ujung ke ujung melindungi pesan **di perjalanan dan di server**, bukan di ponsel yang sudah dikuasai orang lain.

## Yang tidak dilindungi

| Celah | Penjelasan |
|---|---|
| Ponsel dibobol atau dipinjam | Pesan sudah terbuka di layar |
| Tangkapan layar penerima | Penerima bebas menyebarkannya |
| Cadangan di awan | Jika tidak ikut terenkripsi ujung ke ujung, penyedia bisa membacanya |
| Metadata | Server tahu siapa, kapan, seberapa sering, dan ukuran pesan |
| Kunci tidak dicocokkan | Server bisa menyelipkan kunci palsu |
| Aplikasi itu sendiri | Anda mempercayai bahwa aplikasinya jujur |

## Langkah praktis

1. Aktifkan **cadangan terenkripsi** bila aplikasinya menyediakan.
2. Cocokkan **kode keamanan** dengan kontak yang penting.
3. Perhatikan pemberitahuan bahwa kode keamanan berubah. Biasanya karena ganti ponsel, tetapi pastikan.
4. Kunci layar ponsel dan perbarui sistemnya.

## Harga yang dibayar

Karena penyedia tidak memegang kunci, ia juga **tidak bisa memulihkan** pesan Anda. Jika ponsel hilang tanpa cadangan, riwayatnya hilang.

## Gembok tidak selalu berarti ujung ke ujung

Ikon gembok di browser berarti [HTTPS](../penerapan/tls.md): perjalanan ke server terkunci. Itu tidak mengatakan apa pun tentang apakah server bisa membaca isinya.

Berikutnya: [Kuis](kuis.md).
