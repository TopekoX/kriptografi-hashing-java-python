# Man in the Middle

!!! tip "Bahasa sederhananya"
    Penyerang **berpura-pura menjadi Bob** di depan Alice, dan menjadi Alice di depan Bob.

Penyerang tidak perlu memecahkan apa pun. Cukup berada di antara Alice dan Bob, lalu **mengganti** nilai yang dikirim.

![Serangan man in the middle pada Diffie-Hellman](../assets/images/dh-mitm.svg)

1. Alice mengirim $A$. Mallory menahannya dan mengirim $M_1 = g^z$ ke Bob.
2. Bob mengirim $B$. Mallory menahannya dan mengirim $M_2 = g^w$ ke Alice.
3. Alice menghitung $M_2^a = g^{aw}$; Mallory menghitung $A^w$, hasilnya sama.
4. Bob menghitung $M_1^b = g^{bz}$; Mallory menghitung $B^z$, hasilnya sama.

Mallory kini bisa **membaca dan mengubah** semua pesan. Ini serangan **aktif**, berbeda dari penyadapan **pasif** yang hanya mendengarkan.

Akar masalahnya: Alice tidak punya cara mengetahui bahwa $M_2$ bukan dari Bob.

## Penjelasan

**Analogi:** dua orang berkirim surat lewat kurir. Si kurir membuka surat, menyalinnya, lalu meneruskan surat buatannya sendiri ke kedua pihak. Masing-masing mengira sedang berbicara langsung.

**Akibatnya ada dua rahasia:**

| Pasangan | Rahasia |
|---|---|
| Alice dan Mallory | Rahasia 1 |
| Mallory dan Bob | Rahasia 2 |

Saat Alice mengirim pesan, Mallory membukanya dengan rahasia 1, membaca, lalu mengunci ulang dengan rahasia 2. Bob tidak curiga apa pun.

Nama **Mallory** lazim dipakai untuk tokoh penyerang aktif.

Berikutnya: [Autentikasi](autentikasi.md).
