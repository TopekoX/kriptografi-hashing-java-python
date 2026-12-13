# Kuis

??? question "1. Apa gunanya salt?"
    Sandi yang sama menghasilkan hash berbeda, dan tabel hasil hitungan di muka menjadi tidak berguna.

??? question "2. Mengapa SHA-256 polos tidak cocok untuk kata sandi?"
    Terlalu cepat, sehingga penyerang bisa mencoba sangat banyak tebakan.

??? question "3. Apa yang terjadi jika isi satu blok diubah?"
    Hash-nya berubah dan tidak cocok lagi dengan yang dicatat blok berikutnya.

??? question "4. Apakah transaksi Bitcoin dirahasiakan?"
    Tidak. Transaksi ditandatangani, bukan dienkripsi.

??? question "5. Apa fungsi sertifikat pada HTTPS?"
    Membuktikan bahwa kunci publik itu milik situs yang dituju.

??? question "6. Standar Wi-Fi mana yang pertama mewajibkan AES?"
    WPA2.

Berikutnya: [Implementasi Python](python-sandi.md).
