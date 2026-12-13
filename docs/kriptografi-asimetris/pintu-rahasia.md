# Fungsi Pintu Rahasia

Kunci publik dan privat berhubungan secara matematis. Lalu mengapa kunci privat tidak bisa dihitung dari kunci publik? Secara teori bisa, tetapi **butuh waktu yang mustahil**.

## Fungsi satu arah

Fungsi yang **mudah dihitung** ke satu arah, tetapi **sulit dibalik**.

```mermaid
flowchart LR
    A[p = 53, q = 131] -->|mudah: kalikan| B[n = 6943]
    B -->|sulit: faktorkan| A
```

Untuk 6943 Anda masih bisa mencoba-coba. Untuk bilangan ratusan digit, tidak ada komputer biasa yang sanggup dengan metode yang diketahui.

## Pintu rahasia (*trapdoor*)

Fungsi pintu rahasia adalah fungsi satu arah yang **mudah dibalik jika tahu informasi tambahan**. Informasi itulah kunci privat.

!!! note
    Belum ada **bukti matematis** bahwa faktorisasi memang sulit. Keamanannya bertumpu pada fakta bahwa selama puluhan tahun belum ditemukan cara cepat. Komputer kuantum besar, jika kelak ada, bisa memecahkannya dengan algoritma Shor.

## Acak dan bilangan prima

| | Simetris | Asimetris |
|---|---|---|
| Andalan utama | Pengadukan bit dengan kunci acak | Masalah matematika yang sulit |
| Alat | Substitusi, permutasi, XOR | Aritmetika modular, bilangan prima |

Keacakan **tetap penting** pada kriptografi asimetris: bilangan prima untuk kunci harus dipilih secara acak dan tidak bisa ditebak.

Di bab berikutnya kita pelajari aritmetika modular, dasar dari Diffie-Hellman, RSA, dan kurva eliptik.

Berikutnya: [Kuis](kuis.md).
