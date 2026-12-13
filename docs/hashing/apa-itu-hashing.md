# Apa itu Hashing?

!!! tip "Bahasa sederhananya"
    Hash adalah **sidik jari data**: pendek, panjangnya tetap, dan berubah total jika datanya berubah sedikit saja.

**Fungsi hash kriptografis** adalah algoritma matematika yang memetakan data berukuran bebas menjadi deretan bit berpanjang tetap:

$$
H : \{0,1\}^* \to \{0,1\}^d
$$

- Masukannya disebut **pesan**.
- Keluarannya disebut **hash** atau **digest**, sepanjang $d$ bit.

![Fungsi hash mengubah masukan bebas menjadi keluaran tetap](../assets/images/hash-konsep.svg)

Perhatikan bahwa `Halo` dan `Halo!` menghasilkan digest yang sama sekali berbeda.

## Beda dengan enkripsi

| Hal | Enkripsi | Hashing |
|---|---|---|
| Kunci | Ada | Tidak ada |
| Bisa dikembalikan | Ya, dengan kunci | Tidak |
| Panjang hasil | Mengikuti panjang pesan | Tetap |
| Tujuan | Kerahasiaan | Memeriksa keutuhan |

## Beda dengan hash pada struktur data

*Hash table* juga memakai fungsi hash, tetapi yang dikejar adalah **kecepatan**. Hash kriptografis harus **tahan serangan**, sehingga jauh lebih rumit.

!!! note "Heksadesimal"
    Digest biasanya ditulis dalam heksadesimal. Satu karakter mewakili 4 bit, jadi 256 bit ditulis sebagai 64 karakter.

## Penjelasan

**Analogi blender:** buah bisa dijadikan jus, tetapi jus tidak bisa dikembalikan menjadi buah. Buah yang sama menghasilkan rasa yang sama.

**Membaca rumus** $H : \{0,1\}^* \to \{0,1\}^d$: fungsi $H$ menerima deretan bit sepanjang apa pun (tanda $*$) dan mengeluarkan tepat $d$ bit.

**Kegunaan sehari-hari:** memeriksa berkas unduhan, menyimpan kata sandi (dengan cara khusus), dan menandai versi berkas di Git.

Hash **bukan** enkripsi: tidak ada kunci, dan tidak ada tombol "buka".

Berikutnya: [Sifat Fungsi Hash](sifat.md).
