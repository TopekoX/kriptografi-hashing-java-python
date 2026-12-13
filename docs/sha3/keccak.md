# Permutasi Keccak

!!! tip "Bahasa sederhananya"
    Keccak adalah pengaduk di dalam spons: 25 kotak kecil yang dicampur 24 kali.

1600 bit disusun sebagai **5 × 5 lajur**, tiap lajur 64 bit. Permutasi dijalankan **24 ronde**, tiap ronde lima langkah:

| Langkah | Kerja | Guna |
|---|---|---|
| θ (*theta*) | XOR tiap bit dengan paritas dua kolom tetangga | Menyebarkan antar kolom |
| ρ (*rho*) | Memutar bit tiap lajur | Menyebarkan antar posisi bit |
| π (*pi*) | Memindahkan lajur | Menyebarkan antar baris |
| χ (*chi*) | $a_i \oplus (\lnot a_{i+1} \wedge a_{i+2})$ per baris | **Satu-satunya yang tidak linear** |
| ι (*iota*) | XOR konstanta ronde ke satu lajur | Membedakan tiap ronde |

## Contoh χ pada satu baris

Baris 5 bit `1 0 1 1 0` (indeks berputar):

| i | a | a(i+1) | a(i+2) | ¬a(i+1) ∧ a(i+2) | Hasil |
|---|---|---|---|---|---|
| 0 | 1 | 0 | 1 | 1 | 0 |
| 1 | 0 | 1 | 1 | 0 | 0 |
| 2 | 1 | 1 | 0 | 0 | 1 |
| 3 | 1 | 0 | 1 | 1 | 0 |
| 4 | 0 | 1 | 0 | 0 | 0 |

## Padding

Setelah pesan ditambahkan byte `06`, lalu nol, dan bit tertinggi byte terakhir blok dinyalakan.

## Penjelasan

**Bayangkan kubus rubik:** tiap langkah menggeser bagian yang berbeda, dan setelah banyak putaran susunan awal tidak terlihat lagi.

**Arti lambang pada χ:** $\lnot$ berarti balik bit (0 jadi 1), $\wedge$ berarti "dan" (1 hanya jika keduanya 1), $\oplus$ berarti XOR.

**Mengikuti baris $i = 0$:** $a_1 = 0$ dibalik menjadi 1, di-"dan"-kan dengan $a_2 = 1$ hasilnya 1, lalu di-XOR dengan $a_0 = 1$ menjadi 0.

Berikutnya: [Contoh Padding dan SHAKE](shake.md).
