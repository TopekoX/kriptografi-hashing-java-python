# Cara Kerja

!!! tip "Bahasa sederhananya"
    Ponsel dan server menyimpan angka rahasia yang sama. Keduanya mencampurnya dengan jam, lalu mengambil 6 angka dari hasilnya.

## Dari waktu menjadi penghitung

Waktu di komputer dihitung sebagai **jumlah detik sejak 1 Januari 1970**. TOTP membaginya dengan 30 dan membuang sisanya:

$$
T = \left\lfloor \frac{\text{waktu}}{30} \right\rfloor
$$

| Waktu (detik) | $T$ | Artinya |
|---|---|---|
| 31 | 1 | Jendela kedua |
| 59 | 1 | Masih jendela yang sama |
| 60 | 2 | Jendela baru, kode berganti |

Itulah sebabnya kode di ponsel bertahan 30 detik.

## Dari penghitung menjadi 6 angka

```mermaid
flowchart LR
    K["Rahasia"] --> H["HMAC-SHA1"]
    T["Penghitung T"] --> H
    H --> P["Potong 4 byte"]
    P --> M["Ambil 6 angka terakhir"]
    M --> C["Kode OTP"]
```

1. Hitung HMAC dari $T$ dengan kunci rahasia. Hasilnya 20 byte.
2. Lihat 4 bit terakhir. Nilainya (0 sampai 15) menunjuk **posisi potong**.
3. Ambil 4 byte mulai posisi itu, dan hapus bit paling depan.
4. Ambil sisa bagi dengan 1.000.000.

Langkah 2 dan 3 disebut **pemotongan dinamis**: posisi yang diambil bergantung pada isi HMAC sendiri.

SHA-1 sudah [tidak aman untuk tabrakan](../memecahkan-hash/tabrakan.md), tetapi di dalam HMAC sifat yang dipakai berbeda, sehingga masih diterima untuk OTP.

## Isi kode QR

Saat pendaftaran, kode QR berisi teks seperti ini:

```text
otpauth://totp/TokoContoh:ani?secret=GEZDGNBVGY3TQOJQ...&issuer=TokoContoh
```

| Bagian | Arti |
|---|---|
| `totp` | Jenis OTP |
| `TokoContoh:ani` | Nama yang tampil di aplikasi |
| `secret` | **Kunci rahasia**, ditulis dalam Base32 |
| `issuer` | Penerbit |

Base32 hanya memakai huruf A–Z dan angka 2–7, sehingga mudah diketik manual jika kamera rusak. Base32 **bukan enkripsi**: siapa pun yang memotret kode QR itu mendapat kuncinya.

## Jam yang meleset

Jam ponsel bisa berbeda beberapa detik dari jam server, dan orang butuh waktu untuk mengetik. Karena itu server biasanya menerima kode dari jendela **sebelum, sekarang, dan sesudah**.

| Jendela server | Diterima |
|---|---|
| $T - 1$ | Ya |
| $T$ | Ya |
| $T + 1$ | Ya |
| Selain itu | Tidak |

Berikutnya: [Contoh Perhitungan](contoh.md).
