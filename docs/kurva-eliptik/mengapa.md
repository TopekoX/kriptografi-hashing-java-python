# Mengapa ECC?

!!! tip "Bahasa sederhananya"
    ECC memberi keamanan setara RSA dengan **kunci yang jauh lebih pendek**, sehingga lebih hemat dan cepat, terutama di ponsel.

[RSA](../rsa/index.md) masih aman jika kuncinya cukup panjang. Masalahnya, untuk menaikkan tingkat keamanan, panjang kuncinya harus bertambah sangat cepat.

| Tingkat keamanan | RSA | ECC |
|---|---|---|
| 128 bit | 3072 bit | 256 bit |
| 192 bit | 7680 bit | 384 bit |
| 256 bit | 15360 bit | 512 bit |

"Keamanan 128 bit" berarti penyerang butuh sekitar $2^{128}$ operasi.

## RSA dibandingkan ECC

| Hal | RSA | ECC |
|---|---|---|
| Soal sulit | Faktorisasi | Logaritma diskret kurva eliptik |
| Panjang kunci | Panjang | Pendek |
| Membuat kunci | Lambat (mencari prima) | Cepat |
| Membuat tanda tangan | Lebih lambat | Cepat |
| Memeriksa tanda tangan | Sangat cepat | Lebih lambat |
| Kemudahan memahami | Sederhana | Lebih rumit |

Kesulitan kedua soal itu **belum terbukti** secara matematis. Bedanya, untuk faktorisasi sudah ada algoritma yang jauh lebih cepat daripada coba-coba, sedangkan untuk kurva yang dipilih dengan baik belum ada.

!!! warning "Komputer kuantum"
    ECC **tidak** kebal terhadap komputer kuantum. [Algoritma Shor](../memecahkan-rsa/keamanan.md) memecahkan RSA maupun ECC.

## Penjelasan

**Membaca tabel pertama:** baris pertama berarti kunci ECC 256 bit sekuat kunci RSA 3072 bit, sekitar dua belas kali lebih pendek.

**Analogi:** dua gembok sama kuat, satu seberat 3 kg dan satu seberat 250 gram. Untuk dibawa ke mana-mana, yang ringan lebih praktis.

**Harga yang dibayar:** matematikanya lebih rumit untuk dipahami dan lebih mudah salah jika ditulis sendiri. Sebagai pemakai, Anda cukup memanggil pustaka.

Berikutnya: [Kurva Eliptik](kurva.md).
