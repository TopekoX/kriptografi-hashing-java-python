# Enkripsi Hibrida dan OAEP

## Mengapa RSA polos tidak aman

Rumus $c = m^e \bmod n$ saja disebut *textbook RSA*. Masalahnya:

- **Deterministik:** pesan yang sama selalu menghasilkan ciphertext yang sama, sehingga isinya bisa ditebak lalu dicocokkan.
- **Bisa diubah:** hasil kali dua ciphertext adalah ciphertext dari hasil kali kedua pesannya.

Karena itu dipakai **OAEP** (*Optimal Asymmetric Encryption Padding*): pesan dicampur dengan nilai acak dan fungsi hash sebelum dipangkatkan. Fungsi **MGF1** dipakai untuk memperpanjang hash sesuai kebutuhan.

## Mengapa digabung dengan AES

RSA lambat dan hanya muat pesan pendek. Dengan RSA 2048 dan OAEP SHA-256, maksimal **190 byte**.

Solusinya **enkripsi hibrida**:

![Enkripsi hibrida: AES untuk pesan, RSA untuk kunci sesi](../assets/images/rsa-hibrida.svg)

1. Pengirim membuat **kunci sesi** acak.
2. Pesan dikunci dengan [AES](../aes/index.md) memakai kunci sesi itu.
3. Kunci sesi dikunci dengan RSA-OAEP memakai kunci publik penerima.
4. Penerima membuka kunci sesi dengan kunci privat, lalu membuka pesan.

!!! warning "Tag tidak membuktikan pengirim"
    Tag pada AES-GCM membuktikan pesan **tidak diubah** sejak dikunci dengan kunci sesi itu. Ia tidak membuktikan **siapa** pengirimnya, karena siapa pun yang punya kunci publik penerima bisa membuat paket baru. Untuk membuktikan pengirim diperlukan [tanda tangan digital](../memecahkan-diffie-hellman/autentikasi.md).

Berikutnya: [Kuis](kuis.md).
