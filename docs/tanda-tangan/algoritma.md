# Memilih Algoritma

!!! tip "Bahasa sederhananya"
    Ada beberapa algoritma tanda tangan. Halaman ini membantu memilih.

| Algoritma | Dasar | Panjang tanda tangan | Catatan |
|---|---|---|---|
| RSA-PSS 2048 | Faktorisasi | 256 byte | Verifikasi cepat |
| [ECDSA](../kurva-eliptik/ecdsa.md) P-256 | Kurva eliptik | sekitar 64 byte | Butuh $k$ acak yang tidak boleh terulang |
| **Ed25519** | Kurva eliptik | 64 byte | Nonce diturunkan dari kunci dan pesan, tidak bergantung pada pengacak saat menandatangani |
| [ML-DSA](../pasca-kuantum/standar.md) | Kisi (lattice) | sekitar 2,4 KB ke atas | Tahan komputer kuantum |

Untuk sistem baru, Ed25519 pilihan yang baik bila didukung. RSA-PSS dipakai bila perlu cocok dengan sistem lama.

Ed25519 tersedia di JDK sejak versi 15. Pustaka standar Python tidak menyediakannya; gunakan pustaka terpercaya seperti `cryptography`.

## Penjelasan

**Membaca tabel:** "panjang tanda tangan" penting jika jumlahnya banyak, misalnya jutaan transaksi. Ed25519 hanya 64 byte, sedangkan tanda tangan pasca-kuantum ribuan byte.

**Pilihan praktis untuk pemula:**

| Situasi | Pakai |
|---|---|
| Proyek baru | Ed25519 |
| Harus cocok dengan sistem lama | RSA-PSS 2048 atau lebih |
| Ikut standar web yang umum | ECDSA P-256 |

Semuanya aman bila dipakai lewat pustaka resmi. Masalah biasanya muncul dari penyimpanan kunci privat yang ceroboh.

Berikutnya: [Serangan dan Kesalahan](serangan.md).
