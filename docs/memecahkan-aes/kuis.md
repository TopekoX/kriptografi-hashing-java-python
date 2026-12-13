# Kuis

??? question "1. Mengapa AES tidak bisa di-brute-force?"
    Ruang kuncinya minimal $2^{128}$.

??? question "2. Apa bedanya confusion dan diffusion?"
    Confusion memperumit hubungan kunci dengan ciphertext; diffusion menyebarkan pengaruh plaintext ke seluruh ciphertext.

??? question "3. Berapa bit yang diharapkan berubah dari 128 bit jika 1 bit plaintext dibalik?"
    Sekitar 64.

??? question "4. Operasi AES mana yang non-linear?"
    SubBytes (juga dipakai pada ekspansi kunci).

??? question "5. Apakah AES memiliki perfect secrecy?"
    Tidak. Keamanannya komputasional.

Berikutnya: [Implementasi Python](implementasi-python.md).
