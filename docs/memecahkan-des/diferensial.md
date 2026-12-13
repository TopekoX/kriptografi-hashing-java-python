# Kriptanalisis Diferensial

Dipublikasikan Eli Biham dan Adi Shamir sekitar 1990. Perancang DES ternyata sudah mengetahui teknik ini dan memilih isi S-box untuk menahannya.

## Idenya

Ambil **dua** plaintext dengan selisih (XOR) tertentu, lalu amati selisih ciphertext-nya.

$$
\Delta X = X \oplus X' \qquad \Delta Y = S(X) \oplus S(X')
$$

Selisih tidak terpengaruh subkunci, karena $(X \oplus K) \oplus (X' \oplus K) = X \oplus X'$.

## Selisih yang tidak rata

Untuk S-box ke-1 dengan $\Delta X$ = `110100` (heksadesimal `34`), 64 pasangan masukan menghasilkan:

| $\Delta Y$ | 1 | 2 | 3 | 4 | 7 | 8 | 13 | 15 | lainnya |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Muncul | 8 | 16 | 6 | 2 | 12 | 6 | 8 | 6 | 0 |

Jika acak sempurna, tiap nilai muncul sekitar 4 kali. Kenyataannya $\Delta Y = 2$ muncul 16 kali, dan delapan nilai tidak pernah muncul. Ketimpangan ini membantu menebak bit subkunci.

Untuk DES 16 ronde dibutuhkan sekitar $2^{47}$ pasangan **plaintext pilihan**, yaitu plaintext yang ditentukan sendiri oleh penyerang.

## Perbandingan

| Serangan | Data yang dibutuhkan | Praktis? |
|---|---|---|
| Brute force | Sedikit plaintext yang diketahui | Ya |
| Linear | $2^{43}$ plaintext diketahui | Tidak |
| Diferensial | $2^{47}$ plaintext pilihan | Tidak |

Yang menjatuhkan DES adalah **kuncinya yang pendek**.

Berikutnya: [Kuis](kuis.md).
