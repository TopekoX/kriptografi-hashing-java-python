# Apa itu Caesar Cipher?

Caesar cipher adalah **cryptosystem simetris** (kunci rahasia) yang sudah dipakai pada zaman Romawi Kuno, sekitar 2.000 tahun lalu. Namanya diambil dari Julius Caesar.

Ia termasuk **cipher substitusi**: setiap huruf plaintext diganti dengan huruf yang berada sejumlah posisi setelahnya dalam alfabet. Jumlah pergeseran itu adalah **kunci rahasianya**.

![Pergeseran alfabet dengan kunci 3](../assets/images/caesar-geser.svg)

Pengirim dan penerima memakai kunci yang sama, sehingga cipher ini termasuk [enkripsi simetris](../dasar-kriptografi/enkripsi-simetris.md).

## Huruf harus menjadi angka

Komputer menggeser huruf dengan menghitung, jadi setiap huruf perlu **nilai bilangan bulat**. Alfabet Inggris punya 26 huruf, dan penomoran dimulai dari 0:

```text
A  B  C  D  E  F  G  H  I  J  K  L  M
0  1  2  3  4  5  6  7  8  9  10 11 12

N  O  P  Q  R  S  T  U  V  W  X  Y  Z
13 14 15 16 17 18 19 20 21 22 23 24 25
```

## Representasi lain: kode karakter

Komputer sendiri sudah memberi nomor pada setiap karakter. Dalam **ASCII**, `A` bernilai 65, `B` 66, `C` 67, sedangkan `a` bernilai 97, `b` 98, `c` 99. Satu byte (8 bit) bisa menampung 256 nilai, dari 0 sampai 255, sehingga tanda baca dan karakter khusus juga terwakili.

Kita bisa saja memakai kode itu. Namun agar mudah diikuti, materi ini memakai penomoran alfabet sendiri.

Berikutnya: [Enkripsi dan Dekripsi](enkripsi-dan-dekripsi.md).
