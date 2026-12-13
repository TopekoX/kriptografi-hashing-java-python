# Bilangan Acak dan Acak Semu

Keamanan OTP **sepenuhnya** bergantung pada kuncinya yang acak. Bilangan acak adalah deretan yang tidak bisa ditebak lebih baik daripada untung-untungan.

## Tiga jenis pembangkit

| Jenis | Sumber | Sifat | Contoh pemakaian |
|---|---|---|---|
| Acak sejati (TRNG) | Fenomena fisik: derau atmosfer, peluruhan radioaktif, derau listrik | Tidak bisa diprediksi, tetapi lebih lambat dan butuh perangkat | Kunci OTP |
| Acak semu (PRNG) | Rumus dari sebuah **seed** | Cepat, tetapi bisa diulang | Simulasi, permainan |
| Acak semu kriptografis (CSPRNG) | PRNG yang diberi entropi sistem dan dirancang sulit ditebak | Praktis tidak bisa diprediksi | `secrets`, `SecureRandom` |

!!! warning "Acak semu bukan kerahasiaan sempurna"
    Deretan dari PRNG ditentukan seluruhnya oleh seed. Ruang kuncinya menyusut menjadi ruang seed, sebesar apa pun pesannya. Menyetel parameter tidak mengubah hal itu. Dengan CSPRNG, keamanannya kuat secara praktis, tetapi bukan lagi *perfect secrecy* seperti OTP dengan kunci acak sejati.

## Periode

PRNG suatu saat kembali ke keadaan lama lalu **mengulang** deretannya. Panjang sebelum berulang disebut **periode**. Kunci OTP yang berulang berubah menjadi Vigenère, yang bisa dipecahkan dengan [metode Kasiski](../memecahkan-vigenere/index.md).

## Metode kuadrat tengah

Gagasan John von Neumann (akhir 1940-an):

1. Mulai dari seed, misalnya 1234.
2. Kuadratkan: $1234^2 = 1522756$, lalu jadikan 8 digit: `01522756`.
3. Ambil 4 digit tengah: `5227`. Itulah bilangan berikutnya sekaligus seed baru.

## Linear Congruential Generator (LCG)

$$
x_{n+1} = (a \cdot x_n + c) \bmod m
$$

$x_0$ adalah seed. Pilihan $a$, $c$, dan $m$ menentukan periodenya.

## Mencoba keduanya

=== "Java"

    ```java
    --8<-- "java/AcakSemu.java:tengah"
    --8<-- "java/AcakSemu.java:lcg"
    --8<-- "java/AcakSemu.java:utama"
    ```

=== "Python"

    ```python
    --8<-- "python/acak_semu.py:tengah"
    --8<-- "python/acak_semu.py:lcg"
    --8<-- "python/acak_semu.py:utama"
    ```

```text
Kuadrat tengah     : [5227, 3215, 3362, 3030, 1809, 2724, 4201, 6484]
Seed yang macet    : [3792, 3792, 3792, 3792, 3792]
LCG periode pendek : [3, 9, 1, 3, 9, 1, 3, 9, 1]
LCG periode penuh  : [8, 15, 22, 3, 10, 17, 24, 5, 12]
```

- Seed 3792 langsung **macet**: menghasilkan dirinya sendiri terus.
- LCG dengan parameter buruk berulang setiap 3 angka.
- Parameter yang baik memberi periode penuh 26, tetapi polanya tetap bisa dihitung.

!!! danger
    Jangan membuat kunci dengan kedua metode ini, juga tidak dengan `random` (Python) atau `java.util.Random`.

Berikutnya: [Kuis Keacakan](kuis-keacakan.md).
