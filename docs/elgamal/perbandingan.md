# Dibanding RSA dan Diffie-Hellman

!!! tip "Bahasa sederhananya"
    Tiga algoritma yang sering membingungkan pemula, disejajarkan.

| Hal | Diffie-Hellman | ElGamal | [RSA](../rsa/index.md) |
|---|---|---|---|
| Fungsi | Membentuk kunci | Enkripsi | Enkripsi dan tanda tangan |
| Masalah sulit | Logaritma diskret | Logaritma diskret | Faktorisasi |
| Penerima harus aktif | Ya | Tidak | Tidak |
| Acak per pesan | Kunci sesi | $k$ | Lewat padding (OAEP) |
| Ukuran ciphertext | - | 2 × panjang $p$ | 1 × panjang $n$ |

## Kelebihan

- Acak secara bawaan.
- Bisa dipindahkan ke [kurva eliptik](../kurva-eliptik/index.md).
- Bersifat **homomorfik** terhadap perkalian: mengalikan dua ciphertext menghasilkan ciphertext dari hasil kali pesannya. Berguna untuk pemungutan suara.

## Kekurangan

- Ciphertext dua kali lebih panjang.
- Sifat homomorfik itu juga berarti ciphertext bisa diubah.
- Butuh pengacak yang baik **setiap kali** mengenkripsi.

!!! warning "Syarat parameter"
    $p$ harus besar (minimal 2048 bit) dan $p - 1$ harus memiliki faktor prima besar, sama seperti pada [Diffie-Hellman](../diffie-hellman/parameter.md).

## Penjelasan

**Cara mengingatnya:**

| Algoritma | Seperti |
|---|---|
| Diffie-Hellman | Dua orang **meracik bersama** satu kunci |
| ElGamal | Racikan bersama itu dipakai **langsung mengunci pesan** |
| RSA | Gembok yang bisa dikunci siapa saja, dibuka pemiliknya |

**Homomorfik** berarti bisa berhitung pada data terkunci: dari dua ciphertext angka 3 dan 5 bisa dibuat ciphertext angka 15 tanpa membukanya. Pada pemungutan suara, suara bisa dijumlahkan tanpa melihat pilihan masing-masing.

Berikutnya: [Sifat dan Kelemahan](kelemahan.md).
