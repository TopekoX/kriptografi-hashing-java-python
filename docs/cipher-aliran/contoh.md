# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    Satu huruf dikunci dan dibuka lagi, lalu kita lihat apa yang terjadi jika penggunaannya salah.

Enkripsi huruf `K` memakai aliran dari [LFSR 4 bit](lfsr.md) dengan keadaan awal `1000`.

## Enkripsi

| | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 |
|---|---|---|---|---|---|---|---|---|
| `K` (ASCII 75) | 0 | 1 | 0 | 0 | 1 | 0 | 1 | 1 |
| Aliran kunci | 0 | 0 | 0 | 1 | 0 | 0 | 1 | 1 |
| **Ciphertext** | 0 | 1 | 0 | 1 | 1 | 0 | 0 | 0 |

## Dekripsi

XOR ciphertext dengan aliran yang sama mengembalikan `01001011`, yaitu `K`.

## Serangan teks diketahui

Penyerang yang tahu huruf aslinya `K` cukup menghitung:

$$
\text{aliran} = \text{ciphertext} \oplus \text{plaintext} = 00010011
$$

Pada LFSR, delapan bit ini sudah cukup untuk memperoleh seluruh aliran berikutnya. Pada ChaCha20, aliran yang bocor **tidak** membantu menebak kunci atau blok lain.

## Jika nonce terulang

| | Isi |
|---|---|
| $c_1$ | $p_1 \oplus k$ |
| $c_2$ | $p_2 \oplus k$ |
| $c_1 \oplus c_2$ | $p_1 \oplus p_2$, kuncinya lenyap |

## Penjelasan

**Huruf menjadi bit:** komputer menyimpan `K` sebagai angka 75, atau `01001011` dalam biner.

**Membaca tabel enkripsi** per kolom: jika bit pesan dan bit aliran sama, hasilnya 0; jika beda, 1.

**Serangan teks diketahui** berarti penyerang kebetulan tahu isi aslinya, misalnya pesan yang selalu diawali "Kepada Yth." Dari situ ia bisa menghitung aliran kunci di posisi tersebut. Cipher yang baik memastikan potongan aliran itu **tidak berguna** untuk menebak bagian lain.

Berikutnya: [ChaCha20](chacha20.md).
