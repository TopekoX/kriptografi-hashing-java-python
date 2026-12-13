# Apa itu Cipher Aliran?

!!! tip "Bahasa sederhananya"
    Cipher aliran mengunci data **sedikit demi sedikit** dengan cara mencampurnya dengan deretan angka yang dibangkitkan dari kunci.

[One-Time Pad](../one-time-pad/index.md) tidak bisa dipecahkan, tetapi kuncinya harus sepanjang pesan. Cipher aliran mengambil jalan tengah: dari kunci **pendek**, bangkitkan deretan bit **sepanjang apa pun** yang tampak acak.

Bayangkan sebuah mesin yang, setelah diberi benih, terus mengeluarkan angka. Dua orang dengan benih yang sama mendapat deretan yang sama persis.

## Syarat aliran kunci yang baik

| Syarat | Arti |
|---|---|
| Tampak acak | Tidak bisa dibedakan dari acak sungguhan |
| Tidak bisa ditebak | Melihat sebagian tidak membantu menebak sisanya |
| Periode panjang | Deretan tidak segera berulang |
| Kunci tersembunyi | Aliran tidak membocorkan kunci |

[Generator seperti LCG](../one-time-pad/bilangan-acak.md) memenuhi "tampak acak" secara kasar, tetapi **gagal** pada "tidak bisa ditebak".

## Jenis

| Jenis | Aliran kunci bergantung pada |
|---|---|
| Sinkron | Kunci dan nonce saja |
| Menyinkronkan sendiri | Kunci dan beberapa ciphertext sebelumnya, seperti [CFB](../mode-operasi/mode.md) |

## Sejarah singkat

| Cipher | Pemakaian | Status |
|---|---|---|
| A5/1 | GSM | Rusak |
| RC4 (1987) | WEP, TLS lama | Rusak |
| Salsa20, **ChaCha20** | TLS 1.3, SSH, WireGuard | Aman |

## Penjelasan

**Analogi:** dua orang punya buku resep acak yang sama, yang halamannya ditentukan oleh sebuah kata sandi. Pengirim mencampur pesan dengan angka di halaman itu; penerima membuka halaman yang sama dan memisahkannya lagi.

**Arti tiap syarat:**

- *Tampak acak*: tidak ada pola yang terlihat.
- *Tidak bisa ditebak*: walau tahu 1.000 angka pertama, angka ke-1.001 tetap misterius.
- *Periode panjang*: deretan baru berulang setelah sangat lama.

Berikutnya: [Blok dan Aliran](blok-aliran.md).
