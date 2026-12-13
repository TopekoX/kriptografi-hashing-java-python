# Kuis Keacakan

??? question "1. Apa itu seed?"
    Nilai awal yang menentukan seluruh deretan PRNG.

??? question "2. Apa yang terjadi jika dua program memakai seed yang sama?"
    Keduanya menghasilkan deretan yang persis sama.

??? question "3. Apa itu periode?"
    Panjang deretan sebelum mulai berulang.

??? question "4. Dengan x₀ = 2, a = 3, c = 1, m = 10, tentukan dua bilangan pertama."
    $(3 \times 2 + 1) \bmod 10 = 7$, lalu $(3 \times 7 + 1) \bmod 10 = 2$. Periodenya hanya 2.

??? question "5. Modul apa yang dipakai untuk kunci di Python dan Java?"
    `secrets` dan `java.security.SecureRandom`.

Berikutnya: [Membuat Kunci di Python](python-kunci.md).
