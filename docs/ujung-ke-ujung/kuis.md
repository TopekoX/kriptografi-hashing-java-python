# Kuis

??? question "1. Apa bedanya dengan HTTPS biasa?"
    Pada HTTPS server bisa membaca isi; pada ujung ke ujung tidak.

??? question "2. Apa gunanya nomor aman?"
    Memastikan kunci publik tidak ditukar oleh server.

??? question "3. Mengapa tiap pesan memakai kunci baru?"
    Agar kebocoran tidak membuka pesan lama.

??? question "4. Apa yang tetap diketahui server?"
    Metadata: siapa, kapan, dan ukuran pesan.

??? question "5. Apakah ponsel yang dibobol tetap terlindungi?"
    Tidak.

??? question "6. Apa tambahan Double Ratchet dibanding roda gigi HMAC saja?"
    Pertukaran Diffie-Hellman baru, sehingga percakapan bisa pulih setelah bocor.

Berikutnya: [Implementasi Python](implementasi-python.md).
