# Dekripsi

Berbeda dari DES, AES **bukan** struktur Feistel. Setiap langkah harus **dibalik** satu per satu, dari belakang, dengan kunci ronde dalam urutan terbalik.

| Enkripsi | Kebalikannya |
|---|---|
| SubBytes | InvSubBytes: S-box kebalikan |
| ShiftRows | InvShiftRows: geser ke **kanan** |
| MixColumns | InvMixColumns: matriks berisi 14, 11, 13, 9 |
| AddRoundKey | AddRoundKey (XOR membalik dirinya sendiri) |

Berikutnya: [Kuis](kuis.md).
