# Apa itu AES?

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

Berikutnya: [State dan Alur Ronde](state.md).
