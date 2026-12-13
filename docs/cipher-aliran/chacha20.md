# ChaCha20

!!! tip "Bahasa sederhananya"
    ChaCha20 adalah cipher aliran modern yang dipakai di ponsel dan browser. Ia mengaduk 16 angka berulang kali untuk menghasilkan aliran kunci.

Rancangan Daniel J. Bernstein (2008), dibakukan dalam **RFC 8439**. Dipakai pada TLS 1.3, SSH, dan WireGuard.

## Keadaan 4 × 4

Enam belas kata 32 bit disusun sebagai matriks:

| | 0 | 1 | 2 | 3 |
|---|---|---|---|---|
| 0 | konstanta | konstanta | konstanta | konstanta |
| 1 | kunci | kunci | kunci | kunci |
| 2 | kunci | kunci | kunci | kunci |
| 3 | penghitung | nonce | nonce | nonce |

Kunci 256 bit, nonce 96 bit.

## Quarter round

Operasi dasarnya hanya **tambah**, **XOR**, dan **putar bit** (disebut ARX):

```text
a += b;  d ^= a;  d <<<= 16
c += d;  b ^= c;  b <<<= 12
a += b;  d ^= a;  d <<<= 8
c += d;  b ^= c;  b <<<= 7
```

Dilakukan 20 ronde, bergantian pada kolom dan diagonal. Hasilnya ditambahkan ke keadaan awal, menjadi 64 byte aliran kunci.

## Mengapa dipakai selain AES?

Tanpa instruksi AES khusus di prosesor, ChaCha20 lebih cepat, dan lebih mudah ditulis agar waktu jalannya tetap. Untuk pemeriksaan keutuhan ia dipasangkan dengan **Poly1305**.

## Penjelasan

**Kotak 4 × 4** berisi empat jenis bahan:

| Bahan | Analogi |
|---|---|
| Konstanta | Cap pabrik, selalu sama |
| Kunci | Rahasia Anda |
| Penghitung | Nomor halaman |
| Nonce | Nomor surat |

**Arti operasi:** `+=` menambahkan, `^=` meng-XOR, `<<<=` memutar bit ke kiri (yang keluar masuk lagi dari kanan). Ketiganya sangat cepat di prosesor mana pun.

Karena penghitung bertambah tiap 64 byte, setiap potongan pesan mendapat aliran yang berbeda.

Berikutnya: [Kuis](kuis.md).
