# Sifat Fungsi Hash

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

Berikutnya: [Paradoks Ulang Tahun](ulang-tahun.md).
