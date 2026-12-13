# Sifat Fungsi Hash

!!! tip "Bahasa sederhananya"
    Sebuah hash baru layak dipakai untuk keamanan jika memenuhi beberapa syarat. Halaman ini menjelaskannya satu per satu.

| Sifat | Arti |
|---|---|
| **Deterministik** | Masukan yang sama selalu menghasilkan digest yang sama |
| **Cepat dihitung** | Digest mudah diperoleh dari pesan |
| **Efek longsor** | Ubah sedikit masukan, sekitar separuh bit keluaran berubah |
| **Tahan preimage** | Diberi digest $h$, sulit mencari pesan $m$ dengan $H(m) = h$ |
| **Tahan preimage kedua** | Diberi pesan $m_1$, sulit mencari $m_2 \ne m_1$ dengan hash sama |
| **Tahan tabrakan** | Sulit mencari sembarang pasangan $m_1 \ne m_2$ dengan hash sama |

## Tabrakan pasti ada

Kemungkinan masukan tidak terbatas, sedangkan keluaran hanya $2^d$. Jadi tabrakan **pasti ada**. Yang dituntut adalah tabrakan itu **tidak bisa ditemukan** dalam waktu yang masuk akal.

## Tiga tingkat kesulitan

| Serangan | Yang ditentukan | Usaha rata-rata |
|---|---|---|
| Preimage | Digest | $2^d$ |
| Preimage kedua | Pesan pertama | $2^d$ |
| Tabrakan | Tidak ada | $2^{d/2}$ |

Mencari tabrakan jauh lebih mudah karena penyerang bebas memilih **kedua** pesan. Penjelasannya ada di halaman berikutnya.

## Penjelasan

**Tiga "tahan" dalam cerita:**

| Sifat | Pertanyaan penyerang | Contoh |
|---|---|---|
| Preimage | "Saya punya sidik jarinya, siapa orangnya?" | Mencari sandi dari hash bocor |
| Preimage kedua | "Cari dokumen lain yang sidik jarinya sama dengan kontrak ini" | Menukar kontrak |
| Tabrakan | "Buat dua dokumen apa saja yang sidik jarinya sama" | Menyiapkan jebakan |

Yang terakhir paling mudah, karena penyerang bebas menentukan kedua dokumen.

**$2^d$** adalah jumlah kemungkinan sidik jari. Untuk SHA-256, $d = 256$.

Berikutnya: [Paradoks Ulang Tahun](ulang-tahun.md).
