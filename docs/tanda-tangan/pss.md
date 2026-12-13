# RSA-PSS

!!! tip "Bahasa sederhananya"
    PSS adalah cara **membungkus hash** sebelum ditandatangani, agar tidak bisa dipalsukan.

**PSS** (*Probabilistic Signature Scheme*, RFC 8017) adalah padding tanda tangan RSA yang dianjurkan.

## Menyusun blok

1. Hitung hash pesan.
2. Buat **salt** acak.
3. Hitung $H = \text{SHA256}(\text{8 byte nol} \,\|\, \text{hash pesan} \,\|\, \text{salt})$.
4. Susun `nol... 01 salt`, lalu samarkan dengan XOR memakai **MGF1**($H$).
5. Gabungkan: `tersamar || H || bc`, lalu pangkatkan dengan $d$.

**MGF1** memperpanjang $H$ dengan menghitung SHA-256 berulang dengan penghitung.

## Memeriksa

Pangkatkan dengan $e$, buka samarannya, ambil salt, hitung ulang $H$, lalu cocokkan.

Karena ada salt acak, menandatangani pesan yang sama dua kali menghasilkan tanda tangan yang berbeda, dan keduanya sah.

## Penjelasan

**Analogi:** sebelum distempel, surat dimasukkan ke formulir resmi dengan kolom-kolom tertentu dan nomor acak. Penerima memeriksa stempelnya **dan** bentuk formulirnya.

**Istilah:**

| Istilah | Arti |
|---|---|
| Salt | Angka acak sekali pakai |
| MGF1 | Cara memanjangkan hash pendek menjadi sepanjang blok |
| `bc` | Byte penutup sebagai tanda format |

Anda tidak perlu menulisnya sendiri. Di Java cukup memilih `RSASSA-PSS`.

Berikutnya: [Memilih Algoritma](algoritma.md).
