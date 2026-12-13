# Menyerang Logaritma Diskret

!!! tip "Bahasa sederhananya"
    Penyerang mencoba menemukan angka rahasia $d$. Ia hanya berhasil jika $d$ **terlalu kecil**.

Penyerang mengetahui $G$ dan kunci publik $Q = dG$, lalu mencari $d$.

Cara umum terbaik butuh sekitar $\sqrt{n}$ langkah. Salah satunya **baby-step giant-step**, yang juga dipakai pada [Diffie-Hellman](../aritmetika-modular/logaritma-diskret.md):

1. Simpan $jG$ untuk $j = 0 \dots m-1$.
2. Hitung $Q - i\,(mG)$ untuk $i = 0, 1, \dots$
3. Jika hasilnya ada di tabel, maka $d = im + j$.

## Percobaan pada P-256

Kurvanya kuat, tetapi **kunci privatnya sengaja dibuat kecil**:

| Ukuran kunci privat | Langkah |
|---|---|
| 20 bit | 1.805 |
| 24 bit | 7.172 |
| 28 bit | 28.673 |
| 32 bit | 114.689 |
| 256 bit | sekitar $2^{128}$, mustahil |

Setiap tambahan 4 bit membuat pekerjaan menjadi empat kali lipat. Kesimpulannya: kunci privat harus **acak di seluruh rentang** $1 \dots n-1$, bukan angka pendek atau hasil dari kata sandi.

## Penjelasan

**Baby-step giant-step, analoginya:** mencari halaman buku tanpa daftar isi. Alih-alih membalik satu per satu, buat catatan untuk beberapa langkah kecil, lalu melompat jauh-jauh sampai mendarat di salah satu catatan.

**Membaca tabel:** kurvanya sama kuatnya di semua baris; yang berubah hanya panjang angka rahasianya. Kunci 32 bit jatuh dalam hitungan detik.

**Pelajaran:** kurva yang hebat tidak menolong bila kunci dibuat dari tanggal lahir atau kata sandi. Gunakan pengacak yang aman.

Berikutnya: [Nilai k yang Terulang](k-terulang.md).
