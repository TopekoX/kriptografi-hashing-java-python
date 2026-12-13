# Brute Force terhadap AES

## Ruang kunci

| Cipher | Jumlah kunci | Status |
|---|---|---|
| Caesar | $26$ | Mudah dipecahkan |
| Vigenère | $26^{\text{panjang kunci}}$ | Dipecahkan lewat analisis |
| One-Time Pad | $26^{\text{panjang pesan}}$ | Tidak bisa dipecahkan |
| DES | $2^{56}$ | Bisa dicoba semuanya |
| AES-128 | $2^{128}$ | Di luar jangkauan |
| AES-256 | $2^{256}$ | Di luar jangkauan |

## Seberapa besar $2^{128}$?

Andaikan ada mesin yang mencoba **satu miliar miliar** ($10^{18}$) kunci per detik:

| Ruang kunci | Waktu mencoba semuanya |
|---|---|
| $2^{56}$ (DES) | kurang dari 1 detik |
| $2^{128}$ | sekitar $10^{13}$ tahun |
| $2^{256}$ | sekitar $4 \times 10^{51}$ tahun |

Sebagai pembanding, umur alam semesta sekitar $1{,}4 \times 10^{10}$ tahun. Setiap tambahan 1 bit **menggandakan** pekerjaan.

## Serangan yang lebih pintar

Serangan terbaik yang diketahui terhadap AES penuh (*biclique*) membutuhkan sekitar $2^{126}$ operasi untuk AES-128. Hanya sedikit lebih baik daripada brute force, dan tetap mustahil.

Komputer kuantum besar, jika kelak ada, secara teori mempercepat pencarian kunci (algoritma Grover) hingga kekuatan bitnya kira-kira tinggal separuh. Karena itu AES-256 sering dipilih untuk data berumur panjang.

!!! note
    AES **bukan** *perfect secrecy* seperti [OTP](../memecahkan-otp/shannon.md): kuncinya lebih pendek daripada pesannya. Keamanannya bersifat *komputasional*, yaitu aman karena pekerjaannya terlalu besar.

Berikutnya: [Confusion dan Diffusion](confusion-diffusion.md).
