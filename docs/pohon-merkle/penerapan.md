# Di Dunia Nyata

!!! tip "Bahasa sederhananya"
    Pohon Merkle dipakai di banyak alat yang mungkin sudah Anda gunakan.

## Bitcoin

Kepala blok hanya menyimpan **akar Merkle** dari transaksi. Dompet ringan cukup mengunduh kepala blok, lalu meminta bukti untuk transaksinya saja.

Bitcoin menggandakan hash terakhir bila jumlahnya ganjil. Pilihan ini sempat menimbulkan celah (CVE-2012-2459): dua daftar transaksi berbeda menghasilkan akar yang sama.

## Git

```mermaid
flowchart TB
    C["commit"] --> T["pohon folder"]
    C --> P["commit sebelumnya"]
    T --> F1["isi berkas A"]
    T --> F2["pohon subfolder"]
    F2 --> F3["isi berkas B"]
```

Mengubah satu karakter di satu berkas mengubah hash pohonnya, lalu hash commit, dan semua commit sesudahnya. Berkas yang tidak berubah cukup disimpan sekali.

## Certificate Transparency

Semua sertifikat publik ditambahkan ke log berbentuk pohon Merkle. Siapa pun bisa meminta:

| Bukti | Menjawab |
|---|---|
| Keanggotaan | Apakah sertifikat ini tercatat? |
| Konsistensi | Apakah log hanya **ditambah**, tidak diubah? |

## Menyamakan dua salinan

Basis data terdistribusi membandingkan akar lebih dulu. Jika sama, selesai. Jika beda, telusuri hanya cabang yang berbeda, sehingga data yang dikirim sedikit.

## Batasan

Pohon Merkle menjamin **keutuhan**, bukan kebenaran isi, dan tidak merahasiakan data.

## Penjelasan

**Git, contoh sehari-hari:** nomor commit panjang yang Anda lihat adalah hash. Ia mencakup seluruh isi proyek dan riwayat sebelumnya, sehingga riwayat tidak bisa diubah diam-diam.

**Dompet ringan Bitcoin:** ponsel tidak sanggup menyimpan seluruh blockchain. Cukup simpan kepala blok, lalu minta bukti Merkle untuk transaksinya.

**Konsistensi** pada log sertifikat berarti: catatan hari ini masih memuat semua catatan kemarin, tanpa ada yang dihapus.

Berikutnya: [Kuis](kuis.md).
