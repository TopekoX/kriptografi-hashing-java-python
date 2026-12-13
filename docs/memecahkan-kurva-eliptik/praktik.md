# Praktik Aman

!!! tip "Bahasa sederhananya"
    Daftar kebiasaan aman saat memakai ECC di aplikasi.

| Risiko | Pencegahan |
|---|---|
| Kunci privat lemah | Bangkitkan dengan `secrets` atau `SecureRandom` |
| $k$ terulang atau tertebak | Pustaka teruji; $k$ deterministik (RFC 6979) atau **Ed25519** |
| Titik palsu dari lawan | Periksa titik ada di kurva sebelum dipakai |
| Bocoran lewat waktu | Operasi berwaktu tetap |
| Kurva buatan sendiri | Pakai kurva standar: P-256, secp256k1, Curve25519 |

Pada RFC 6979, $k$ diturunkan dari kunci privat dan hash pesan. Pesan berbeda menghasilkan $k$ berbeda tanpa bergantung pada pembangkit acak saat menandatangani.

Di Java, `Signature` sejak JDK 15 sudah mendukung `Ed25519`.

!!! note "Komputer kuantum"
    Semua pencegahan di atas tidak menahan [algoritma Shor](../memecahkan-rsa/keamanan.md). Untuk jangka panjang diperlukan kriptografi pasca-kuantum.

## Penjelasan

**Arti tiap risiko dalam bahasa sederhana:**

| Risiko | Maksudnya |
|---|---|
| Kunci lemah | Angka rahasianya mudah ditebak |
| $k$ bermasalah | Angka sekali pakai tidak benar-benar acak |
| Titik palsu | Lawan mengirim titik yang bukan dari kurva untuk memancing kunci Anda |
| Bocoran waktu | Lama perhitungan membocorkan isi kunci |

**Deterministik** berarti masukan yang sama selalu menghasilkan $k$ yang sama, tetapi pesan yang berbeda menghasilkan $k$ berbeda. Tidak perlu pengacak saat menandatangani.

**Ringkasnya untuk pemula:** pakai Ed25519 atau X25519 dari pustaka resmi.

Berikutnya: [Kuis](kuis.md).
