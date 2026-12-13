# Mengapa Bilangan Prima?

## Prinsip Kerckhoffs

Sistem kripto harus tetap aman walaupun **semua hal selain kunci** diketahui umum. Algoritma AES dan RSA terbuka; keamanannya ada pada kunci.

## Faktor kecil mudah ditemukan

Bilangan besar belum tentu sulit difaktorkan. Jika ia punya faktor kecil, faktor itu cepat ketemu.

Karena itu RSA membuat $n = p \times q$ dari **dua prima besar** yang dipilih acak. Hanya ada dua faktor itu, dan keduanya besar, sehingga tidak ada jalan pintas yang mudah.

Pemilihannya tetap harus benar: prima yang terlalu berdekatan atau dipakai bersama oleh dua kunci bisa dibongkar.

Berikutnya: [Kuis](kuis.md).
