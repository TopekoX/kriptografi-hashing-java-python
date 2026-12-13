# Enkripsi dan Dekripsi

!!! tip "Bahasa sederhananya"
    Mengunci pesan berarti **menggeser** setiap huruf ke depan sebanyak angka rahasia. Membukanya berarti menggeser ke belakang sebanyak angka yang sama. Angka rahasia itu disebut **kunci**.

    Bayangkan jam dinding: setelah angka 12 kembali ke 1. Alfabet diperlakukan sama, setelah Z kembali ke A.

Enkripsi dan dekripsi adalah **fungsi** dengan dua masukan: huruf dan kunci.

## Enkripsi

Untuk setiap huruf plaintext bernomor $x$ dengan kunci $n$:

$$
E_n(x) = (x + n) \bmod 26
$$

Setiap huruf diproses satu per satu.

## Mengapa perlu modulo?

**Modulo** adalah sisa pembagian. Ia menjaga hasil tetap berada di rentang 0 sampai 25.

Misalnya huruf X ($x = 23$) dengan kunci 4. Hasil penjumlahannya 27, padahal tidak ada huruf bernomor 27. Saat mencapai ujung alfabet, kita **mulai lagi dari awal**:

$$
(23 + 4) \bmod 26 = 27 \bmod 26 = 1 \quad (\text{huruf B})
$$

## Dekripsi

Dekripsi adalah operasi kebalikannya: nomor huruf **dikurangi** kunci.

$$
D_n(x) = (x - n) \bmod 26
$$

!!! warning "Hasil negatif"
    Huruf B ($x = 1$) dengan kunci 4 menghasilkan $1 - 4 = -3$. Dalam matematika, $-3 \bmod 26 = 23$ (huruf X). Tidak semua bahasa pemrograman berperilaku begitu, seperti akan terlihat pada [implementasi Java](java-dekripsi.md).

## Penjelasan

**Membaca rumus** $E_n(x) = (x + n) \bmod 26$:

| Lambang | Artinya |
|---|---|
| $E$ | Fungsi **e**nkripsi (mengunci) |
| $x$ | Nomor huruf asli: A = 0, B = 1, ..., Z = 25 |
| $n$ | Kunci, yaitu banyaknya geseran |
| $\bmod 26$ | Ambil sisa pembagian dengan 26, agar tetap di dalam alfabet |

Komputer tidak bisa "menggeser huruf" secara langsung, sehingga langkahnya selalu: **huruf → angka → hitung → huruf lagi**. Contoh dengan kunci 3: huruf C bernomor 2, lalu $2 + 3 = 5$, dan nomor 5 adalah F.

Dekripsi ($D$) melakukan kebalikannya. Karena itu pengirim dan penerima harus **sepakat memakai kunci yang sama** sebelum bertukar pesan.

Berikutnya: [Contoh Perhitungan](contoh.md).
