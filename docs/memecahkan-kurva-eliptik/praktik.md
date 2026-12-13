# Praktik Aman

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

Berikutnya: [Kuis](kuis.md).
