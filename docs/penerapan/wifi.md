# Keamanan Wi-Fi

Sinyal Wi-Fi bisa ditangkap siapa pun di sekitarnya, jadi isinya harus dienkripsi.

| Standar | Tahun | Enkripsi | Status |
|---|---|---|---|
| WEP | 1999 | RC4 | **Rusak**: kunci bisa dipulihkan dalam hitungan menit |
| WPA | 2003 | RC4 dengan TKIP | Usang |
| WPA2 | 2004 | AES (CCMP) | Masih aman jika kata sandinya kuat |
| WPA3 | 2018 | AES, dengan pertukaran kunci SAE | Dianjurkan |

WPA hanyalah perbaikan sementara agar perangkat lama tetap bisa dipakai. AES baru diwajibkan pada **WPA2**.

## Mengapa WEP gagal

WEP membentuk kunci RC4 dari **IV 24 bit** ditambah kunci tetap. IV dikirim terang-terangan.

- Hanya ada $2^{24}$ (sekitar 16,8 juta) IV.
- Menurut [paradoks ulang tahun](../hashing/ulang-tahun.md), IV acak sudah 50% berpeluang terulang setelah sekitar **5.000 paket**.
- IV sama berarti aliran kunci sama, sama seperti [memakai ulang One-Time Pad](../memecahkan-otp/kelemahan.md).

$$
c_1 \oplus c_2 = p_1 \oplus p_2
$$

Kelemahan RC4 sendiri pada kunci yang berawalan IV membuat kunci WEP bisa dipulihkan.

Berikutnya: [Kuis](kuis.md).
