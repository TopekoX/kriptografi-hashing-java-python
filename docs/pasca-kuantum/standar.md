# Standar Baru

!!! tip "Bahasa sederhananya"
    Daftar algoritma pengganti yang sudah dibakukan.

NIST menerbitkan tiga standar pertama pada Agustus 2024:

| Standar | Nama | Kegunaan | Dasar |
|---|---|---|---|
| FIPS 203 | **ML-KEM** (Kyber) | Membentuk kunci bersama | Kisi |
| FIPS 204 | **ML-DSA** (Dilithium) | Tanda tangan | Kisi |
| FIPS 205 | **SLH-DSA** (SPHINCS+) | Tanda tangan | Hash |

## Masa peralihan

Banyak sistem memakai cara **hibrida**: algoritma lama dan baru sekaligus, misalnya `X25519MLKEM768` pada TLS. Sambungan tetap aman selama salah satunya belum patah.

ML-KEM dan ML-DSA masuk ke JDK mulai versi 24. Contoh di bab ini memakai JDK 17 ke atas, sehingga berupa **tiruan kecil** untuk memahami gagasannya.

## Penjelasan

**Dua kebutuhan, jangan tertukar:**

| Singkatan | Kepanjangan | Menggantikan |
|---|---|---|
| KEM | *Key Encapsulation Mechanism*: mengirim kunci dengan aman | Diffie-Hellman, ECDH |
| DSA | *Digital Signature Algorithm*: tanda tangan | RSA, ECDSA |

**Hibrida** seperti memakai dua gembok berbeda pada satu pintu: pencuri harus membongkar keduanya. Ini berjaga-jaga karena algoritma baru belum teruji selama yang lama.

Berikutnya: [Berbasis Hash](lamport.md).
