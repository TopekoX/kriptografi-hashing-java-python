# Dekripsi

!!! tip "Bahasa sederhananya"
    Membuka AES berarti melakukan setiap gerakan **secara terbalik**, mulai dari yang terakhir.

Berbeda dari DES, AES **bukan** struktur Feistel. Setiap langkah harus **dibalik** satu per satu, dari belakang, dengan kunci ronde dalam urutan terbalik.

| Enkripsi | Kebalikannya |
|---|---|
| SubBytes | InvSubBytes: S-box kebalikan |
| ShiftRows | InvShiftRows: geser ke **kanan** |
| MixColumns | InvMixColumns: matriks berisi 14, 11, 13, 9 |
| AddRoundKey | AddRoundKey (XOR membalik dirinya sendiri) |

## Penjelasan

**Analogi:** jika Anda membungkus kado dengan urutan *masukkan ke kotak, lakban, bungkus kertas*, maka membukanya *lepas kertas, buka lakban, keluarkan*.

Jadi kalau enkripsi terakhir adalah AddRoundKey dengan kunci ke-10, dekripsi **mulai** dengan kunci ke-10.

Karena tiap gerakan harus punya kebalikan, S-box dirancang satu-satu (tidak ada dua masukan dengan keluaran sama), dan matriks MixColumns punya matriks pembalik. Itu sebabnya program AES lebih panjang pada bagian dekripsi dibanding DES.

Berikutnya: [Kuis](kuis.md).
