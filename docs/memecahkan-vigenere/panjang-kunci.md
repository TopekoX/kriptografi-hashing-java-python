# Menemukan Panjang Kunci

## Potongan yang berulang

Cari potongan **minimal 3 huruf** yang muncul lebih dari sekali di ciphertext. Potongan 1–2 huruf terlalu sering kebetulan.

Jika sebuah kata muncul dua kali dan jaraknya **kelipatan panjang kunci**, keduanya bertemu huruf kunci yang sama, sehingga hasil enkripsinya juga sama:

```text
posisi :  0         10
pesan  :  PESAN.....PESAN
kunci  :  KUNCI.....KUNCI
sandi  :  sama      sama
```

## Faktor dari jarak

Hitung jarak antar kemunculan, lalu lihat bilangan apa yang paling sering membaginya. Misalnya jaraknya 25, 10, dan 20:

| Jarak | Faktorisasi |
|---:|---|
| 25 | $5 \times 5$ |
| 10 | $2 \times 5$ |
| 20 | $2 \times 2 \times 5$ |

Angka **5** membagi ketiganya, jadi panjang kunci diperkirakan 5.

## Waspada kebetulan

Potongan bisa sama secara kebetulan, sebab satu huruf ciphertext bisa berasal dari banyak pasangan. Selain itu, pembagi kecil seperti 2 membagi **setengah** dari semua bilangan acak.

Karena itu yang dinilai adalah **kelebihan dari kebetulan**:

$$
\text{skor}(n) = \text{banyak jarak yang habis dibagi } n - \frac{\text{banyak semua jarak}}{n}
$$

Pada contoh di halaman implementasi ada 56 jarak:

| $n$ | Habis dibagi | Skor |
|---:|---:|---:|
| 2 | 28 | 0,0 |
| 3 | 26 | 7,3 |
| **5** | **55** | **43,8** |
| 10 | 27 | 21,4 |

!!! note
    Untuk data yang sangat besar, potongan berulang bisa dicari lebih cepat dengan struktur data seperti *suffix tree*. Untuk belajar, pencarian sederhana sudah cukup.

Berikutnya: [Mencari Huruf Kunci](huruf-kunci.md).
