# Confusion dan Diffusion

!!! tip "Bahasa sederhananya"
    Cipher yang baik harus **membingungkan** (confusion) dan **menyebarkan** (diffusion). Dua kata itu adalah syarat mutu.

Claude Shannon merumuskan dua sifat yang harus dimiliki cipher yang kuat.

## Confusion

Hubungan antara **kunci** dan ciphertext harus serumit mungkin. Setiap bit ciphertext bergantung pada banyak bit kunci, sehingga ciphertext tidak memberi petunjuk tentang kunci.

Pada AES, peran ini terutama dipegang **SubBytes** (S-box non-linear), bersama pencampuran kunci.

## Diffusion

Pengaruh setiap bit **plaintext** harus menyebar ke seluruh ciphertext, sehingga pola statistik teks asli hilang. Membalik satu bit masukan seharusnya mengubah **sekitar separuh** bit keluaran. Gejala ini disebut ***avalanche effect*** (efek longsor).

Pada AES, peran ini dipegang **ShiftRows** dan **MixColumns**.

```mermaid
flowchart LR
    A[1 byte berbeda] -->|ronde 1| B[4 byte berbeda]
    B -->|ronde 2| C[16 byte berbeda]
```

## Mengapa separuh?

Jika tiap bit keluaran berubah dengan peluang 50%, penyerang tidak bisa membedakan "masukan berubah sedikit" dari "masukan sama sekali lain".

## Bandingkan dengan cipher klasik

| Cipher | Ubah 1 huruf plaintext |
|---|---|
| Caesar | 1 huruf ciphertext berubah |
| Vigenère | 1 huruf ciphertext berubah |
| AES | Seluruh blok 16 byte teraduk |

Itulah sebabnya [analisis frekuensi](../memecahkan-caesar/analisis-frekuensi.md) tidak berguna terhadap AES.

## Penjelasan

**Analogi membuat jus:**

- **Confusion:** dari rasa jus, Anda sulit menebak takaran resepnya (kunci).
- **Diffusion:** setetes sirup menyebar ke seluruh gelas, tidak menggumpal di satu tempat.

**Efek longsor**, gambaran nyata: enkripsi `SALDO 100` dan `SALDO 101` dengan kunci yang sama. Pada Vigenère, hasilnya hanya beda satu huruf, sehingga penyerang tahu di mana perubahannya. Pada AES, kedua hasil tampak tidak berhubungan sama sekali.

Ini berlaku **per blok** 16 byte. Penyebaran ke blok lain adalah tugas [mode operasi](../mode-operasi/index.md).

Berikutnya: [Di Mana Kelemahannya?](kelemahan.md).
