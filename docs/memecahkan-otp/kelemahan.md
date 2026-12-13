# Kelemahan dalam Praktik

!!! tip "Bahasa sederhananya"
    Gemboknya sempurna, tetapi orang bisa salah memakainya. Halaman ini tentang tiga kesalahan itu.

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

## Penjelasan

**Kunci dipakai ulang**, contoh kecil dengan angka:

| | Pesan | Kunci | Ciphertext |
|---|---:|---:|---:|
| Pesan 1 | 10 | 7 | 17 |
| Pesan 2 | 14 | 7 | 21 |

Selisih ciphertext $21 - 17 = 4$, sama dengan selisih pesan $14 - 10 = 4$. Kunci 7 **hilang dari hitungan**. Penyerang yang menebak pesan 1 langsung mendapat pesan 2.

Karena itulah namanya *one-time*: sekali pakai, lalu dimusnahkan.

Berikutnya: [Kuis](kuis.md).
