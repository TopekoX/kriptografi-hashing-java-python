# Man in the Middle

Penyerang tidak perlu memecahkan apa pun. Cukup berada di antara Alice dan Bob, lalu **mengganti** nilai yang dikirim.

![Serangan man in the middle pada Diffie-Hellman](../assets/images/dh-mitm.svg)

1. Alice mengirim $A$. Mallory menahannya dan mengirim $M_1 = g^z$ ke Bob.
2. Bob mengirim $B$. Mallory menahannya dan mengirim $M_2 = g^w$ ke Alice.
3. Alice menghitung $M_2^a = g^{aw}$; Mallory menghitung $A^w$, hasilnya sama.
4. Bob menghitung $M_1^b = g^{bz}$; Mallory menghitung $B^z$, hasilnya sama.

Mallory kini bisa **membaca dan mengubah** semua pesan. Ini serangan **aktif**, berbeda dari penyadapan **pasif** yang hanya mendengarkan.

Akar masalahnya: Alice tidak punya cara mengetahui bahwa $M_2$ bukan dari Bob.

Berikutnya: [Autentikasi](autentikasi.md).
