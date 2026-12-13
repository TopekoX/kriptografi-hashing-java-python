# Apa itu Komputer Kuantum?

!!! tip "Bahasa sederhananya"
    Komputer kuantum adalah jenis mesin lain yang sangat unggul pada **beberapa** soal matematika, termasuk soal yang melindungi RSA.

Komputer biasa menyimpan **bit**: 0 atau 1. Komputer kuantum memakai **qubit**, yang keadaannya bisa berupa gabungan (*superposisi*) 0 dan 1, dan beberapa qubit bisa saling terkait (*entanglement*).

!!! warning "Salah paham umum"
    Komputer kuantum **bukan** mencoba semua kunci sekaligus. Saat diukur, hasilnya hanya satu. Keunggulannya muncul pada masalah berstruktur khusus, tempat algoritmanya bisa memperbesar peluang jawaban yang benar.

## Mengapa RSA dan ECC terdampak?

Faktorisasi dan logaritma diskret punya struktur **berulang** (periodik), dan menemukan periode adalah hal yang dikuasai algoritma Shor. Enkripsi simetris tidak punya struktur semacam itu.

## Dua istilah yang sering tertukar

| Istilah | Berjalan di | Dasar keamanan |
|---|---|---|
| Kriptografi **pasca-kuantum** | Komputer biasa | Masalah matematika yang sulit bagi komputer kuantum |
| Kriptografi **kuantum** (misalnya QKD) | Perangkat fisika khusus | Hukum fisika |

Bab ini membahas yang pertama.

## Seberapa dekat?

Mematahkan RSA-2048 memerlukan mesin yang jauh lebih besar dan lebih stabil daripada yang ada saat ini. Kapan terwujud belum bisa dipastikan.

## Penjelasan

**Analogi:** komputer biasa seperti orang yang mencoba jalan di labirin satu per satu. Komputer kuantum bukan orang yang mencoba semua jalan sekaligus, melainkan punya cara khusus membaca **pola** labirin tertentu. Labirin tanpa pola tetap sulit baginya.

**Yang perlu diingat pemula:**

- Kriptografi pasca-kuantum berjalan di laptop dan ponsel biasa.
- Belum ada mesin kuantum yang bisa membongkar RSA 2048.
- Persiapan dilakukan sekarang karena pergantian sistem butuh bertahun-tahun.

Berikutnya: [Ancaman Kuantum](ancaman.md).
