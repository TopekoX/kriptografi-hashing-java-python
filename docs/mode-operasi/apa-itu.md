# Apa itu Mode Operasi?

!!! tip "Bahasa sederhananya"
    AES hanya bisa mengunci **16 huruf** sekali jalan. Mode operasi adalah cara memakai AES untuk pesan yang lebih panjang.

AES ibarat stempel yang hanya muat **16 byte** sekali cap. Pesan nyata bisa berukuran megabyte. **Mode operasi** adalah aturan memakai stempel itu berulang kali.

## Mengapa tidak cukup dipotong-potong?

Mengecap tiap potongan secara terpisah (ECB) membuat potongan yang sama menghasilkan cap yang sama. Penyerang bisa melihat bagian mana yang berulang tanpa membuka apa pun. Mode yang baik membuat hasil tiap blok bergantung pada **sesuatu yang berbeda**: ciphertext sebelumnya, atau nomor urut.

## Istilah

| Istilah | Arti |
|---|---|
| Blok | Potongan berukuran tetap, 16 byte pada AES |
| IV (*Initialization Vector*) | Nilai awal agar pesan yang sama menghasilkan ciphertext berbeda |
| Nonce | Angka yang hanya dipakai sekali |
| Padding | Tambahan agar panjang pesan pas kelipatan blok |
| Penghitung (*counter*) | Bilangan yang naik satu untuk tiap blok |

## Lima mode dasar

ECB, CBC, CFB, OFB, dan CTR dibakukan NIST dalam **SP 800-38A** (2001). Setelahnya ada mode untuk keperluan khusus:

| Mode | Kegunaan |
|---|---|
| GCM, CCM | Enkripsi sekaligus [pemeriksaan keutuhan](../autentikasi-pesan/aead.md) |
| XTS | Enkripsi penyimpanan, misalnya disk |

## Penjelasan

**Contoh:** pesan 40 byte dipotong menjadi 16 + 16 + 8 byte. Lalu muncul pertanyaan:

- Apakah tiap potongan dikunci sendiri-sendiri?
- Apakah potongan kedua boleh "tahu" potongan pertama?
- Bagaimana dengan sisa 8 byte?

Jawaban atas pertanyaan itulah yang membedakan ECB, CBC, CTR, dan lainnya.

**IV dan nonce** adalah angka awal yang berbeda untuk tiap pesan, agar mengirim pesan yang sama dua kali tidak menghasilkan ciphertext yang sama. Angka ini boleh terlihat orang.

Berikutnya: [Mengapa Mode Penting](mengapa.md).
