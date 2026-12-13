# Kuis

??? question "1. Mengapa brute force tidak bisa memecahkan OTP?"
    Semua pesan dengan panjang yang sama muncul sebagai hasil, sehingga tidak bisa dibedakan.

??? question "2. Apa arti perfect secrecy?"
    $P(M \mid C) = P(M)$: ciphertext tidak memberi informasi tentang pesan.

??? question "3. Informasi apa yang tetap bocor pada OTP?"
    Panjang pesan.

??? question "4. Mengapa seed yang lemah berbahaya?"
    Seluruh kunci ditentukan seed, sehingga penyerang cukup mencoba semua seed.

??? question "5. Sebutkan dua alasan OTP jarang dipakai."
    Kunci harus sepanjang pesan dan sulit dipertukarkan; acak sejati tidak mudah diperoleh.

Berikutnya: [Implementasi Python](implementasi-python.md).
