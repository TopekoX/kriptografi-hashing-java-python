# PBKDF2

!!! tip "Bahasa sederhananya"
    PBKDF2 sengaja **mengulang-ulang** hitungan yang sama ratusan ribu kali agar menebak menjadi mahal.

**PBKDF2** (RFC 8018) mengulang [HMAC](../autentikasi-pesan/hmac.md) ribuan kali.

```mermaid
flowchart LR
    S["salt + nomor blok"] --> U1["U1 = HMAC"]
    U1 --> U2["U2 = HMAC(U1)"]
    U2 --> U3["... Uc"]
    U1 --> X(("XOR"))
    U2 --> X
    U3 --> X
    X --> T["kunci"]
```

Kata sandi menjadi kunci HMAC. Semua hasil antara di-XOR, sehingga tidak ada putaran yang bisa dilewati.

## Parameter

| Parameter | Anjuran |
|---|---|
| Salt | Acak, minimal 16 byte, unik |
| Jumlah putaran | 600.000 untuk HMAC-SHA256 (anjuran OWASP) |
| Panjang keluaran | Sesuai kebutuhan, misalnya 32 byte |

Simpan salt dan jumlah putaran bersama hash, agar putaran bisa dinaikkan kelak.

## Kelemahan

PBKDF2 hanya butuh sedikit memori, sehingga GPU dan perangkat khusus bisa menjalankan ribuan tebakan paralel.

## Penjelasan

**Membaca diagram:** salt masuk ke HMAC pertama menghasilkan U1. U1 dimasukkan lagi menghasilkan U2, dan seterusnya. Semua U dicampur dengan XOR menjadi kunci.

**Mengapa tidak bisa dipotong?** U yang ke-600.000 hanya bisa dihitung setelah 599.999 sebelumnya. Tidak ada jalan pintas, baik bagi Anda maupun penyerang.

**Pemakaian nyata:** cukup panggil `hashlib.pbkdf2_hmac` atau `SecretKeyFactory`.

Berikutnya: [Contoh Perhitungan](contoh.md).
