# Apa yang Bisa Diserang?

!!! tip "Bahasa sederhananya"
    Hash tidak bisa dibalik, tetapi penyerang bisa **menebak** isinya lalu mencocokkan.

Memecahkan hash **bukan** mendekripsi: tidak ada kunci. Penyerang mengejar salah satu dari ini:

| Sasaran | Artinya | Biaya ideal (n bit) |
|---|---|---|
| Preimage | Cari pesan dari hash | $2^n$ |
| Preimage kedua | Cari pesan lain dengan hash sama | $2^n$ |
| Tabrakan | Cari dua pesan sembarang dengan hash sama | $2^{n/2}$ ([ulang tahun](../hashing/ulang-tahun.md)) |
| Salah pakai | Manfaatkan cara pemakaiannya | Sering sangat murah |

## Mengapa kata sandi berbeda?

Untuk SHA-256, $2^{256}$ percobaan mustahil. Tetapi kata sandi **tidak** dipilih acak dari $2^{256}$ kemungkinan.

| Kata sandi | Kemungkinan |
|---|---|
| 4 huruf kecil | $26^4 \approx 457$ ribu |
| 8 huruf kecil | $26^8 \approx 209$ miliar |
| 12 karakter acak (94 jenis) | $\approx 4{,}8 \times 10^{23}$ |

Penyerang menebak **masukannya**, lalu membandingkan hash.

!!! warning "Etika"
    Lakukan hanya pada data buatan sendiri atau dengan izin tertulis. Membobol akun orang lain adalah tindak pidana.

## Penjelasan

**Analogi sidik jari:** dari sebuah sidik jari Anda tidak bisa menggambar wajah pemiliknya. Tetapi jika punya daftar tersangka, Anda bisa mencocokkan satu per satu.

**Membaca tabel kemungkinan:** tiap tambahan satu huruf mengalikan jumlah tebakan dengan banyaknya jenis huruf. Itu sebabnya kata sandi panjang jauh lebih kuat.

Hash yang kuat tidak menyelamatkan kata sandi yang lemah.

Berikutnya: [Brute Force dan Kamus](tebak.md).
