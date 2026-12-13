# Apa itu Kriptografi?

## Definisi

!!! abstract "Definisi sederhana"
    **Kriptografi** adalah ilmu untuk **menjaga keamanan informasi** dengan teknik matematika, sehingga pesan hanya bisa dibaca oleh yang berhak, dan penerima dapat mengetahui jika pesan itu telah diubah atau dipalsukan.

Secara **akademis**, kriptografi adalah cabang ilmu yang mempelajari **teknik matematika** untuk mewujudkan aspek-aspek keamanan informasi, yaitu kerahasiaan, integritas data, autentikasi, dan nirsangkal, dalam komunikasi yang mungkin dihadiri pihak lawan.

Rumusan tersebut merangkum pandangan para ahli:

| Sumber | Inti pengertian |
|---|---|
| Menezes, van Oorschot, dan Vanstone, *Handbook of Applied Cryptography* (1996) | Studi teknik matematika yang berkaitan dengan aspek keamanan informasi |
| Bruce Schneier, *Applied Cryptography* (1996) | Ilmu sekaligus seni menjaga pesan tetap aman |
| Ronald Rivest (1990) | Komunikasi di tengah kehadiran pihak lawan |

Kata *kriptografi* berasal dari bahasa Yunani *kryptós* (tersembunyi) dan *gráphein* (menulis).

## Gambaran sederhana

Bayangkan Anda mengirim surat lewat banyak perantara. Surat dalam amplop biasa bisa dibuka dan dibaca siapa saja di jalan. Sekarang masukkan surat itu ke **kotak bergembok** yang kuncinya hanya dimiliki Anda dan penerima. Perantara tetap bisa memegang kotaknya, tetapi tidak bisa membaca isinya.

Dalam dunia digital, gemboknya adalah **algoritma** dan anak kuncinya adalah **kunci kriptografi**.

Misalkan Alice mengirim pesan kepada Bob lewat jaringan yang disadap Eve:

![Perbandingan komunikasi tanpa dan dengan kriptografi](../assets/images/apa-itu-kriptografi.svg)

Kita tidak selalu bisa mencegah Eve menyadap. Yang bisa kita lakukan adalah membuat hasil sadapannya **tidak berguna**.

## Kriptografi, kriptanalisis, dan kriptologi

| Istilah | Yang dipelajari | Peran |
|---|---|---|
| Kriptografi | Cara **melindungi** informasi | Pembuat sandi |
| Kriptanalisis | Cara **membongkar** perlindungan tanpa kunci | Pemecah sandi |
| Kriptologi | Gabungan keduanya | Induk keilmuan |

Keduanya saling membutuhkan: sebuah algoritma baru dipercaya setelah lama diuji oleh para kriptanalis.

## Tujuan keamanan

Kriptografi tidak hanya soal merahasiakan pesan. Ada empat tujuan yang sering disebut:

| Tujuan | Pertanyaan yang dijawab | Contoh alat |
|---|---|---|
| Kerahasiaan (*confidentiality*) | Siapa saja yang bisa membaca? | Enkripsi |
| Integritas (*integrity*) | Apakah pesan diubah di jalan? | Hash, MAC |
| Autentikasi (*authentication*) | Benarkah pengirimnya Alice? | MAC, tanda tangan digital |
| Nirsangkal (*non-repudiation*) | Bisakah pengirim mengelak? | Tanda tangan digital |

Bab ini berfokus pada **kerahasiaan**, yaitu enkripsi.

## Mengapa kriptografi dibutuhkan?

### Komunikasi militer

Sejak dahulu, pihak yang berperang perlu mengirim perintah tanpa terbaca lawan. Contoh yang terkenal adalah **Enigma**, mesin sandi yang dipakai Jerman Nazi pada Perang Dunia II. Di Inggris, Alan Turing bersama tim di Bletchley Park, melanjutkan hasil kerja para ahli matematika Polandia, merancang mesin *Bombe* untuk menemukan pengaturan Enigma. Bombe tidak sekadar mencoba semua kemungkinan, tetapi memanfaatkan potongan teks yang sudah bisa ditebak untuk mempersempit pencarian.

Pelajaran pentingnya: sandi yang terlihat rumit tetap bisa dipecahkan jika ada kelemahan dalam desain atau cara pakainya.

### Kehidupan sehari-hari

- **Situs web (HTTPS)**: kata sandi dan data formulir dienkripsi selama dikirim.
- **Perbankan dan pembayaran**: transfer dana dan transaksi kartu dilindungi agar tidak dicuri atau diubah.
- **Aplikasi pesan**: enkripsi *end-to-end* membuat penyedia layanan tidak bisa membaca isi percakapan.
- **Penyimpanan data**: disk dan data sensitif di database dienkripsi. Kata sandi pengguna tidak dienkripsi, melainkan disimpan sebagai hasil *hash* khusus.

### Blockchain dan mata uang kripto

Bitcoin, Ethereum, dan sejenisnya sangat bergantung pada kriptografi: **tanda tangan digital** (berbasis *elliptic curve*) membuktikan bahwa pemilik dana menyetujui transaksi, dan **fungsi hash** menjaga agar riwayat transaksi sulit diubah.

!!! note "Transaksi Bitcoin tidak dirahasiakan"
    Isi transaksi di blockchain publik bisa dibaca siapa saja. Kriptografi di sana dipakai untuk keaslian dan integritas, bukan untuk menyembunyikan isi.

## Istilah dasar

![Alur enkripsi dan dekripsi](../assets/images/alur-enkripsi.svg)

Plaintext
:   Data asli yang bisa dibaca atau dipakai langsung. Bukan hanya teks: gambar, video, dan file biner juga plaintext.

Ciphertext
:   Hasil enkripsi. Tampak seperti data acak dan tidak bisa dipakai sebelum didekripsi.

Enkripsi
:   Proses mengubah plaintext menjadi ciphertext sehingga hanya pihak berwenang yang bisa membacanya.

Dekripsi
:   Kebalikannya: mengembalikan ciphertext menjadi plaintext.

Kunci (*key*)
:   Nilai yang menentukan hasil enkripsi dan dekripsi. Tanpa kunci yang tepat, ciphertext tidak bisa dibuka.

Algoritma (*cipher*)
:   Langkah-langkah enkripsi dan dekripsi.

!!! tip "Rahasiakan kuncinya, bukan algoritmanya"
    **Prinsip Kerckhoffs** menyatakan sistem harus tetap aman walaupun semua hal tentangnya diketahui, kecuali kuncinya. Karena itu algoritma modern dipublikasikan dan diuji oleh banyak ahli.

## Enkripsi sebagai fungsi

Enkripsi bisa dipandang sebagai fungsi dengan dua masukan: plaintext $P$ dan kunci $K$. Hasilnya ciphertext $C$:

$$
C = E_K(P)
$$

Dekripsi adalah fungsi kebalikannya:

$$
P = D_K(C)
$$

Keduanya harus memenuhi $D_K(E_K(P)) = P$: apa yang dienkripsi harus bisa kembali persis seperti semula.

## Contoh pertama

Program berikut memakai operasi **XOR** (`^`). Sifat XOR yang berguna: jika dilakukan dua kali dengan nilai yang sama, data kembali ke asalnya, $(P \oplus K) \oplus K = P$.

Misalnya huruf `H` (72) dengan kunci 42:

```text
H       = 01001000
42      = 00101010
XOR     = 01100010   (ciphertext)
XOR 42  = 01001000   (kembali menjadi H)
```

=== "Java"

    ```java title="Pengantar.java"
    --8<-- "java/Pengantar.java"
    ```

=== "Python"

    ```python title="pengantar.py"
    --8<-- "python/pengantar.py"
    ```

Keluaran:

```text
Plaintext : Halo Bob
Ciphertext: YktGRQpoRUg=
Dekripsi  : Halo Bob
```

Hasil XOR berupa byte yang belum tentu bisa dicetak, jadi ditampilkan dalam **Base64**.

!!! danger "Jangan dipakai sungguhan"
    Kunci di atas hanya punya 256 kemungkinan. Komputer bisa mencoba semuanya dalam sekejap. Cara mencoba semua kemungkinan ini disebut **brute force**.

## Enkripsi, encoding, dan hashing

Pemula sering tertukar antara ketiganya:

| | Tujuan | Butuh kunci? | Bisa dikembalikan? |
|---|---|---|---|
| Encoding (Base64) | Mengubah format data | Tidak | Ya, oleh siapa saja |
| Enkripsi (AES, RSA) | Merahasiakan data | Ya | Ya, oleh pemegang kunci |
| Hashing (SHA-256) | Membuat "sidik jari" data | Tidak | Tidak |

Base64 pada contoh di atas **bukan** pengaman. Ia hanya cara menampilkan byte.

## Ringkasan

- Kriptografi mengamankan komunikasi dari pihak ketiga.
- Enkripsi mengubah plaintext menjadi ciphertext memakai kunci; dekripsi membalikkannya.
- Keamanan seharusnya bertumpu pada kerahasiaan kunci.

Berikutnya: [Enkripsi Simetris](enkripsi-simetris.md).
