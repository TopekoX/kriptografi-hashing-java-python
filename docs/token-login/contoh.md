# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    Kita buat token dengan cap mainan agar terlihat mengapa perubahan ketahuan, dan mengapa capnya harus sulit ditiru.

## Mengubah teks menjadi Base64

Teks `ani` terdiri atas 3 byte: 97, 110, 105. Tulis dalam biner lalu potong per **6 bit**:

```text
huruf    a        n        i
biner    01100001 01101110 01101001
per 6    011000 010110 111001 101001
angka    24     22     57     41
huruf    Y      W      5      p
```

Hasilnya `YW5p`. Membaliknya cukup menjalankan langkah yang sama dari bawah.

## Cap mainan

Aturan: jumlahkan nomor huruf pesan, tambah kunci rahasia 57, ambil dua angka terakhir. A = 1, B = 2, dan seterusnya.

| Isi | Jumlah huruf | Cap |
|---|---|---|
| `ANI` | 1 + 14 + 9 = 24 | (24 + 57) mod 100 = **81** |

Token yang dikirim: `ANI.81`.

## Server memeriksa

Server menghitung ulang dari `ANI` dan mendapat 81. Cocok, diterima.

## Penipu mengubah isi

Penipu mengirim `ANA.81`. Server menghitung: $1 + 14 + 1 = 16$, lalu $(16 + 57) \bmod 100 = 73$. Tidak cocok, ditolak.

## Mengapa cap mainan ini berbahaya?

Penipu melihat `ANI.81` dan tahu aturannya. Ia menghitung kunci: $81 - 24 = 57$. Setelah itu ia bisa membuat cap sah untuk isi apa pun.

HMAC-SHA256 tidak bisa dihitung mundur seperti itu. Satu-satunya jalan adalah **menebak kunci**, sehingga kuncinya harus panjang dan acak.

Berikutnya: [Serangan dan Praktik Aman](serangan.md).
