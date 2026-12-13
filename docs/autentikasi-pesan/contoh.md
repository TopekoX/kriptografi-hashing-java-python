# Contoh: MAC yang Buruk

!!! tip "Bahasa sederhananya"
    Kita sengaja membuat MAC yang jelek, supaya tahu **apa yang salah** dan mengapa standar seperti HMAC dibutuhkan.

Mencoba merancang MAC sendiri membantu memahami syaratnya. Aturan mainan: jumlahkan nomor huruf (A=1, ..., Z=26), tambah kunci, ambil sisa bagi 100.

$$
\text{tag} = (\text{jumlah huruf} + K) \bmod 100
$$

## Membuat tag, K = 57

| Pesan | Jumlah | Tag |
|---|---|---|
| `HALO` | 8 + 1 + 12 + 15 = 36 | (36 + 57) mod 100 = **93** |
| `LAHO` | 12 + 1 + 8 + 15 = 36 | **93** |

## Mengapa rusak?

1. Penyerang menukar urutan huruf; tag tetap sah.
2. Dari satu pasangan, kunci langsung ketemu: $K = (93 - 36) \bmod 100 = 57$.
3. Tag hanya punya 100 kemungkinan, sehingga bisa ditebak.

## Yang diperbaiki HMAC

| Cacat | HMAC-SHA256 |
|---|---|
| Urutan tidak berpengaruh | Satu bit berubah, seluruh tag berubah |
| Kunci bisa dihitung balik | Hash tidak bisa dibalik |
| Tag pendek | 256 bit |

!!! warning
    Jangan memakai MAC buatan sendiri di aplikasi nyata.

## Penjelasan

**`mod 100`** berarti ambil dua digit terakhir: 36 + 57 = 93.

**Bagaimana penyerang menghitung kunci?** Ia melihat pesan `HALO` dan tag 93. Aturannya diketahui umum, jadi ia menghitung jumlah huruf (36) sendiri, lalu $93 - 36 = 57$. Sekarang ia bisa membuat tag sah untuk pesan apa pun.

**Pelajaran:** MAC yang baik harus membuat penyerang tidak bisa berhitung mundur, walaupun ia tahu seluruh aturannya.

Berikutnya: [HMAC](hmac.md).
