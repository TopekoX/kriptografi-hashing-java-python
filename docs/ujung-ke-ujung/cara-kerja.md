# Cara Kerja

!!! tip "Bahasa sederhananya"
    Kedua ponsel bertukar kunci publik lewat server, menghitung rahasia yang sama, lalu memastikan bahwa server tidak menukar kuncinya.

## Menyepakati rahasia

```mermaid
sequenceDiagram
    participant A as Ponsel Ani
    participant S as Server
    participant B as Ponsel Budi
    A->>S: kunci publik Ani
    B->>S: kunci publik Budi
    S->>A: kunci publik Budi
    S->>B: kunci publik Ani
    A->>A: hitung rahasia
    B->>B: hitung rahasia yang sama
    A->>S: pesan terkunci
    S->>B: pesan terkunci
```

Kunci privat tidak pernah meninggalkan ponsel.

Aplikasi pesan juga harus bekerja saat penerima sedang tidak aktif. Karena itu tiap ponsel menitipkan beberapa kunci publik di server sejak awal. Skema ini disebut **X3DH** pada protokol Signal.

## Celah: server menukar kunci

Server yang membagikan kunci publik bisa saja memberikan **kuncinya sendiri**. Ini serangan [orang di tengah](../memecahkan-diffie-hellman/mitm.md): server membaca pesan lalu menguncinya ulang.

## Nomor aman

Penangkalnya: kedua ponsel meringkas **kedua kunci publik** menjadi deretan angka.

$$
\text{nomor aman} = \text{ringkasan}(\text{kunci publik Ani},\ \text{kunci publik Budi})
$$

| Keadaan | Di ponsel Ani | Di ponsel Budi |
|---|---|---|
| Jujur | 30404 38348 | 30404 38348 |
| Server menyusup | 87330 18575 | angka yang berbeda |

Ani dan Budi mencocokkannya **lewat jalur lain**, misalnya bertemu langsung atau menelepon. Di aplikasi pesan, fitur ini biasanya bernama *safety number* atau *kode keamanan*, lengkap dengan kode QR.

Berikutnya: [Kunci yang Terus Berganti](ratchet.md).
