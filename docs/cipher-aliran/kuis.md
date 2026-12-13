# Kuis

??? question "1. Apakah cipher aliran memerlukan padding?"
    Tidak.

??? question "2. Apa beda cipher aliran dengan One-Time Pad?"
    Aliran kuncinya dibangkitkan dari kunci pendek, bukan benar-benar acak sepanjang pesan.

??? question "3. Berapa ronde ChaCha20?"
    20.

??? question "4. Apa syarat terpenting saat memakai nonce?"
    Tidak boleh terulang dengan kunci yang sama.

??? question "5. Apakah ChaCha20 saja mendeteksi perubahan pesan?"
    Tidak. Perlu Poly1305 atau MAC lain.

Berikutnya: [Implementasi Python](implementasi-python.md).
