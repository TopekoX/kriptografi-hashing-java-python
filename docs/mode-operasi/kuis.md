# Kuis

??? question "1. Mengapa ECB membocorkan pola?"
    Blok plaintext yang sama menghasilkan blok ciphertext yang sama.

??? question "2. Mode mana yang tidak memerlukan padding?"
    CFB, OFB, dan CTR.

??? question "3. Apakah CTR memerlukan fungsi dekripsi AES?"
    Tidak.

??? question "4. Apa akibatnya jika nonce CTR terulang?"
    Aliran kunci sama, sehingga XOR dua ciphertext sama dengan XOR dua plaintext.

??? question "5. Apakah enkripsi CBC mencegah pesan diubah?"
    Tidak. Perlu pemeriksaan keutuhan.

Berikutnya: [Implementasi Python](implementasi-python.md).
