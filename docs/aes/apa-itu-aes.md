# Apa itu AES?

!!! tip "Bahasa sederhananya"
    **AES** adalah pengganti DES dan cipher simetris yang paling banyak dipakai saat ini: di Wi-Fi, HTTPS, aplikasi pesan, sampai enkripsi penyimpanan ponsel.

| Ciri | DES | AES |
|---|---|---|
| Ukuran blok | 64 bit | **128 bit** |
| Ukuran kunci | 56 bit efektif | **128, 192, atau 256 bit** |
| Jumlah ronde | 16 | **10, 12, atau 14** |
| Struktur | Feistel | Substitusi dan permutasi |

Jumlah ronde mengikuti panjang kunci:

| Varian | Kunci | Ronde | Kunci ronde |
|---|---:|---:|---:|
| AES-128 | 16 byte | 10 | 11 |
| AES-192 | 24 byte | 12 | 13 |
| AES-256 | 32 byte | 14 | 15 |

Kunci ronde selalu **satu lebih banyak** daripada jumlah ronde, karena ada satu pencampuran kunci sebelum ronde pertama.

Berbeda dari Feistel yang hanya mengolah separuh blok tiap ronde, AES mengolah **seluruh blok** pada setiap ronde.

## Penjelasan

**Latar belakang:** kunci DES terlalu pendek. NIST mengadakan sayembara terbuka, dan pada 2001 memilih rancangan **Rijndael** karya Joan Daemen dan Vincent Rijmen.

**Membaca tabel perbandingan:**

- **Blok 128 bit** berarti sekali olah 16 huruf.
- **Kunci 128, 192, atau 256 bit** adalah tiga pilihan; makin panjang, makin banyak ronde.
- **Kunci ronde** adalah potongan kunci per putaran. Jumlahnya ronde + 1 karena ada satu pencampuran di awal.

Untuk pemula, AES-128 sudah cukup dipelajari. Varian lain caranya sama, hanya lebih banyak putaran.

Berikutnya: [State dan Alur Ronde](state.md).
