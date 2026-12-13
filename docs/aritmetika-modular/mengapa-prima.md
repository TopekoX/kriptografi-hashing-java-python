# Mengapa Bilangan Prima?

!!! tip "Bahasa sederhananya"
    Rahasia RSA adalah dua bilangan prima besar. Halaman ini menjelaskan mengapa harus prima dan harus besar.

## Prinsip Kerckhoffs

Sistem kripto harus tetap aman walaupun **semua hal selain kunci** diketahui umum. Algoritma AES dan RSA terbuka; keamanannya ada pada kunci.

## Faktor kecil mudah ditemukan

Bilangan besar belum tentu sulit difaktorkan. Jika ia punya faktor kecil, faktor itu cepat ketemu.

Karena itu RSA membuat $n = p \times q$ dari **dua prima besar** yang dipilih acak. Hanya ada dua faktor itu, dan keduanya besar, sehingga tidak ada jalan pintas yang mudah.

Pemilihannya tetap harus benar: prima yang terlalu berdekatan atau dipakai bersama oleh dua kunci bisa dibongkar.

## Penjelasan

**Bandingkan dua angka yang sama-sama "besar":**

| Angka | Kesulitan memfaktorkan |
|---|---|
| 1.000.000 | Mudah: jelas habis dibagi 2 dan 5 |
| Hasil kali dua prima besar | Sulit: tidak ada faktor kecil sama sekali |

**Prinsip Kerckhoffs, analoginya:** cara kerja gembok boleh diketahui semua orang, dan gembok itu tetap aman selama anak kuncinya tidak disalin. Sistem yang hanya aman karena caranya dirahasiakan akan runtuh begitu caranya bocor.

Berikutnya: [Kuis](kuis.md).
