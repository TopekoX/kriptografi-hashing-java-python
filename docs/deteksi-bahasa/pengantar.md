# Mengapa Perlu Deteksi Bahasa?

Brute force pada Caesar cipher menghasilkan 27 kandidat. Manusia bisa menemukan yang benar dalam hitungan detik. Namun cipher yang lebih rumit, seperti Vigenère atau DES, memiliki kemungkinan kunci yang jauh terlalu banyak untuk diperiksa satu per satu. Komputer harus bisa **menilai sendiri** apakah sebuah teks masuk akal.

## Dua pendekatan

| Pendekatan | Cara kerja | Kelebihan | Kekurangan |
|---|---|---|---|
| Kamus | Cek setiap kata di daftar kata | Sederhana, mudah dibuat | Bergantung pada kelengkapan kamus |
| Machine learning | Model belajar dari contoh kalimat | Lebih luwes | Butuh data latih dan penyetelan |

Bab ini memakai **pendekatan kamus**.

## Alur kerjanya

```mermaid
flowchart TD
    A[Teks hasil dekripsi] --> B[Pecah menjadi kata]
    B --> C[Hitung kata yang ada di kamus]
    C --> D{Persentase di atas ambang?}
    D -->|ya| E[Bahasa Indonesia]
    D -->|tidak| F[Bukan]
```

Contoh: dari 5 kata, 4 ditemukan di kamus. Persentasenya $\frac{4}{5} \times 100 = 80\%$. Jika ambangnya 60%, teks itu dianggap bahasa Indonesia.

## Kamus yang dipakai

File `kata_indonesia.txt` berisi beberapa ratus kata umum, ditulis satu kata per baris dengan huruf besar:

```text
...
BELAJAR
BELUM
BENAR
BENTENG
...
```

Kamus ini sengaja kecil agar mudah dibaca dan ditambah. Untuk pemakaian serius, gunakan daftar kata yang jauh lebih lengkap dan periksa lisensinya.

Berikutnya: [Memuat Kamus di Python](python-kamus.md).
