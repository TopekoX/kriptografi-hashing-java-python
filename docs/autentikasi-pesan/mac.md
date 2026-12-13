# Message Authentication Code

!!! tip "Bahasa sederhananya"
    MAC itu seperti **stempel rahasia**: hanya pemegang kunci yang bisa membuatnya, dan stempelnya berbeda untuk tiap isi surat.

**MAC** adalah *tag* pendek yang dihitung dari pesan **dan kunci rahasia**.

```mermaid
sequenceDiagram
    participant A as Alice
    participant B as Bob
    Note over A,B: berbagi kunci K
    A->>B: pesan + tag = MAC(K, pesan)
    B->>B: hitung ulang MAC(K, pesan)
    B->>B: sama? terima : tolak
```

| Alat | Kunci | Keutuhan | Keaslian | Nirsangkal |
|---|---|---|---|---|
| [Hash](../hashing/index.md) | Tidak ada | Hanya kerusakan tak sengaja | Tidak | Tidak |
| MAC | Bersama | Ya | Ya | **Tidak** |
| [Tanda tangan digital](../kurva-eliptik/ecdsa.md) | Privat/publik | Ya | Ya | Ya |

MAC tidak memberi nirsangkal karena penerima memegang kunci yang sama, sehingga ia juga bisa membuat tag itu.

!!! warning
    MAC tidak mencegah pesan lama **dikirim ulang**. Sertakan nomor urut atau waktu di dalam pesan.

## Penjelasan

**Membaca diagram:**

1. Alice dan Bob sudah punya kunci K yang sama.
2. Alice menghitung tag dari pesan dan K, lalu mengirim keduanya.
3. Bob menghitung tag sendiri dari pesan yang **diterima**.
4. Jika sama, pesan asli. Jika beda, pesan sudah berubah atau pengirimnya bukan pemegang kunci.

**Arti nirsangkal:** tidak bisa mengelak. Karena Bob juga memegang K, ia bisa saja membuat tag sendiri. Maka tag tidak membuktikan kepada orang ketiga bahwa Alice yang membuatnya. Untuk itu dipakai [tanda tangan digital](../tanda-tangan/index.md).

Berikutnya: [Contoh: MAC yang Buruk](contoh.md).
