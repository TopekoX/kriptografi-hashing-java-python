# Kuis

??? question "1. Apa langkah tersulit dalam memecahkan RSA?"
    Memfaktorkan $n$ menjadi $p$ dan $q$.

??? question "2. Kunci publik (7, 143). Berapa d?"
    $143 = 11 \times 13$, $\varphi = 120$. $7 \times 103 = 721 \equiv 1$, jadi $d = 103$.

??? question "3. Mengapa p dan q tidak boleh berdekatan?"
    Faktorisasi Fermat menemukannya dalam sedikit langkah.

??? question "4. Dua modulus berbagi satu prima. Bagaimana mencarinya?"
    Hitung FPB kedua modulus.

??? question "5. Mengapa e = 3 tanpa padding berbahaya untuk pesan pendek?"
    $m^3 < n$, sehingga $m$ didapat dengan akar pangkat tiga.

??? question "6. Apa ancaman komputer kuantum terhadap RSA?"
    Algoritma Shor dapat memfaktorkan $n$ dengan cepat.

Berikutnya: [Implementasi Python](implementasi-python.md).
