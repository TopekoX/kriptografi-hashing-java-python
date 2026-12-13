# Kelemahan dalam Praktik

OTP sempurna secara teori. Yang bisa jebol adalah **pemakaiannya**.

## 1. Kunci tidak benar-benar acak

Komputer menghasilkan bilangan acak semu. Jika kunci dibuat PRNG biasa dari sebuah **seed**, penyerang cukup mencoba semua seed. Ruang kunci $26^{n}$ menyusut menjadi ruang seed. Jika periodenya pendek, kunci berulang dan OTP berubah menjadi [Vigenère](../memecahkan-vigenere/index.md).

## 2. Pertukaran kunci

Kunci sepanjang pesan harus sampai ke penerima dengan aman. Jika ada saluran seaman itu, pesannya bisa sekalian dikirim lewat sana. OTP hanya masuk akal jika kunci bisa dibagikan **jauh hari sebelumnya**, misalnya diserahkan langsung.

## 3. Kunci dipakai ulang

Selisih dua ciphertext sama dengan selisih dua pesan:

$$
(C_1 - C_2) \bmod n = (P_1 - P_2) \bmod n
$$

Penyerang lalu menebak sebuah kata pada satu pesan, menghitung potongan pesan lainnya, dan menggeser posisinya sampai terbaca. Teknik ini disebut ***crib dragging***.

## Ringkasan

| Syarat yang dilanggar | Akibat |
|---|---|
| Acak sejati | Seed bisa ditebak |
| Sepanjang pesan | Menjadi Vigenère |
| Sekali pakai | Isi kedua pesan bisa diurai |
| Dirahasiakan | Pesan langsung terbaca |

Berikutnya: [Kuis](kuis.md).
