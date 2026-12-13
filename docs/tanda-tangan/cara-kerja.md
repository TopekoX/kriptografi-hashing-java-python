# Cara Kerja

Yang ditandatangani bukan pesan utuh, melainkan [hash](../hashing/index.md)-nya.

```mermaid
flowchart LR
    G["Pembangkit kunci"] --> KS["Kunci privat"]
    G --> KP["Kunci publik"]
    KS --> S
    KP --> V
    M["Pesan"] --> H["Hash"]
    H --> S["Tanda tangani<br>(kunci privat)"]
    S --> T["Tanda tangan"]
    M --> V["Verifikasi<br>(kunci publik)"]
    T --> V
    V --> R["Sah / tidak"]
```

Mengapa di-hash dulu?

- Algoritma kunci publik lambat dan hanya menerima masukan pendek.
- Hash mengikat tanda tangan pada **seluruh** isi pesan.

## Gambaran contoh

Ani ingin meminta Budi membayar Rp100.000. Budi harus yakin permintaan itu benar dari Ani dan jumlahnya tidak diubah.

Sebelum bisa menandatangani, Ani membuat **sepasang kunci** satu kali. Kunci privat dan kunci publik dihasilkan **bersamaan** oleh satu proses, sehingga keduanya berpasangan. Kunci privat disimpan Ani, kunci publik diberikan kepada Budi.

![Ani membuat sepasang kunci, menandatangani pesan, Budi memeriksanya, dan pesan yang diubah ditolak](../assets/images/tanda-tangan-contoh.svg)

| Kunci | Siapa yang punya | Gunanya |
|---|---|---|
| **Privat** | Hanya Ani | Membuat tanda tangan |
| **Publik** | Siapa saja, termasuk Budi | Memeriksa tanda tangan |

Ibaratnya, hanya Ani yang memiliki stempelnya, tetapi semua orang bisa mengecek apakah cap itu asli dan cocok dengan isi surat.

!!! note
    `7F3A…` hanya contoh. Tanda tangan sebenarnya jauh lebih panjang, dan nilainya berbeda untuk tiap pesan. Pesannya sendiri tetap bisa dibaca siapa saja.

## Yang dijamin

| Sifat | Arti |
|---|---|
| Keaslian | Dibuat oleh pemegang kunci privat |
| Keutuhan | Pesan tidak berubah |
| Nirsangkal | Pembuatnya sulit menyangkal, karena hanya ia yang punya kunci privat |

Tanda tangan **tidak** merahasiakan pesan. Bandingkan dengan [MAC](../autentikasi-pesan/mac.md), yang tidak memberi nirsangkal.

!!! warning
    Verifikasi hanya berarti jika kunci publiknya benar milik orang yang dimaksud. Masalah itu dijawab [sertifikat](../pki/index.md).

Berikutnya: [Contoh Perhitungan](contoh.md).
