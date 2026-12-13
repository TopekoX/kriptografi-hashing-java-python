# Sifat dan Kelemahan

!!! tip "Bahasa sederhananya"
    ElGamal dasar punya sifat yang harus dipahami sebelum dipakai: hasilnya selalu berubah, tetapi **bisa diutak-atik** orang.

## Acak secara bawaan

Pesan yang sama menghasilkan ciphertext berbeda, karena $k$ selalu baru. Ini berbeda dari [RSA polos](../rsa/algoritma.md) yang deterministik. Harganya: ciphertext dua kali sepanjang $p$.

## k tidak boleh dipakai ulang

Jika dua pesan memakai $k$ yang sama, penyerang yang tahu $m_1$ langsung mendapat:

$$
m_2 = c_2' \cdot m_1 \cdot c_2^{-1} \bmod p
$$

Kesalahan sejenis pada ECDSA [membocorkan kunci privat](../memecahkan-kurva-eliptik/k-terulang.md).

## Bisa diubah

Mengalikan $c_2$ dengan 2 membuat hasil dekripsi menjadi $2m$, tanpa mengetahui kunci. ElGamal polos tidak boleh dipakai begitu saja.

## Pemakaian sekarang

Untuk mengenkripsi data, dipakai skema turunannya yang menggabungkan Diffie-Hellman dengan cipher simetris dan [pemeriksaan keutuhan](../autentikasi-pesan/aead.md), misalnya **ECIES**. Skema tanda tangan **DSA** juga turunan gagasan ElGamal.

## Penjelasan

**Acak bawaan:** mengirim "YA" dua kali menghasilkan dua ciphertext berbeda, sehingga pengintip tidak tahu jawabannya sama.

**Bahaya $k$ kembar:** dua pesan tertutup cat yang sama. Jika satu isinya diketahui, catnya bisa dihitung, lalu dipakai membuka yang lain.

**Bisa diubah:** jika $c_2$ adalah tawaran harga terkunci, orang di tengah jalan bisa melipatgandakannya tanpa tahu angkanya. Karena itu enkripsi perlu dipasangkan dengan pemeriksaan keutuhan.

Berikutnya: [Kuis](kuis.md).
