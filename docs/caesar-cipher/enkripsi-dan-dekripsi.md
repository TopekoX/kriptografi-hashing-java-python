# Enkripsi dan Dekripsi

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

Berikutnya: [Contoh Perhitungan](contoh.md).
