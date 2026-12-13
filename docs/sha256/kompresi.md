# Fungsi Kompresi

!!! tip "Bahasa sederhananya"
    Inilah mesin pengaduknya: delapan angka diaduk 64 kali bersama potongan pesan.

Delapan kata keadaan diberi nama $a$ sampai $h$. Tiap ronde menghitung:

$$
T_1 = h + \Sigma_1(e) + Ch(e,f,g) + K_i + w_i
\qquad
T_2 = \Sigma_0(a) + Maj(a,b,c)
$$

lalu semua kata bergeser satu posisi, dengan $a = T_1 + T_2$ dan $e = d + T_1$.

## Ch dan Maj

| Fungsi | Arti | Contoh x=1100, y=1010, z=0110 |
|---|---|---|
| $Ch(x,y,z)$ | *Choose*: bit x memilih y (1) atau z (0) | `1010` |
| $Maj(x,y,z)$ | *Majority*: suara terbanyak | `1110` |

Keduanya **tidak linear**, sehingga hash tidak bisa dibalik dengan aljabar sederhana.

## Asal konstanta

| Konstanta | Diambil dari |
|---|---|
| Nilai awal (8) | Bagian pecahan akar **kuadrat** 8 bilangan prima pertama |
| $K_i$ (64) | Bagian pecahan akar **pangkat tiga** 64 bilangan prima pertama |

Angka semacam ini disebut *nothing-up-my-sleeve*: siapa pun bisa memeriksa bahwa perancang tidak menyelipkan nilai khusus.

## Langkah penutup

Setelah 64 ronde, hasilnya **ditambahkan** ke keadaan sebelum ronde. Tanpa penambahan ini, ronde bisa dijalankan mundur.

## Penjelasan

**Membaca tanpa takut:** tiap ronde hanya melakukan tiga jenis hal, yaitu memutar bit, membandingkan bit, dan menjumlahkan.

**Ch, contoh per bit:** jika bit $x$ bernilai 1, ambil bit $y$; jika 0, ambil bit $z$. Seperti sakelar.

**Maj:** tiga orang memberi suara 0 atau 1, pemenangnya yang terbanyak.

Setelah 64 ronde, hampir setiap bit keluaran bergantung pada setiap bit masukan. Anda tidak perlu menghafal rumusnya untuk memakai SHA-256.

Berikutnya: [Kuis](kuis.md).
