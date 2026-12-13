# Triple DES

!!! tip "Bahasa sederhananya"
    **Triple DES** menjalankan DES tiga kali agar kuncinya efektif lebih panjang, tanpa harus membuat cipher baru.

Untuk memperpanjang umur DES, algoritmanya dijalankan **tiga kali**, biasanya dengan urutan enkripsi, dekripsi, enkripsi (EDE):

$$
C = E_{K_3}\big(D_{K_2}(E_{K_1}(P))\big)
$$

```mermaid
flowchart LR
    P[Plaintext] --> A[Enkripsi K1] --> B[Dekripsi K2] --> C[Enkripsi K3] --> S[Ciphertext]
```

Jika $K_1 = K_2 = K_3$, dua langkah pertama saling meniadakan dan hasilnya sama dengan DES biasa. Ini dibuat agar tetap kompatibel dengan sistem lama.

## Mengapa bukan dua kali?

Enkripsi ganda terlihat memberi 112 bit, tetapi serangan ***meet-in-the-middle*** memecahnya dengan usaha sekitar $2^{57}$: penyerang mengenkripsi dari sisi plaintext, mendekripsi dari sisi ciphertext, lalu mencari nilai tengah yang sama. Harganya adalah memori yang sangat besar. Karena serangan yang sama, tiga kunci (168 bit) hanya memberi kekuatan sekitar 112 bit.

## Status sekarang

Triple DES lambat, dan bloknya hanya 64 bit. NIST tidak lagi mengizinkannya untuk enkripsi baru sejak akhir 2023. Penggantinya adalah **AES**.

## Penjelasan

**Urutan EDE** terdengar aneh karena langkah tengahnya "dekripsi". Ingat, dekripsi dengan kunci yang **berbeda** bukan membuka kunci, melainkan mengacak lagi. Alasannya kecocokan dengan sistem lama: jika ketiga kunci sama, hasilnya persis DES tunggal.

**Meet-in-the-middle, secara sederhana.** Pada enkripsi dua kali, penyerang tidak perlu mencoba semua pasangan kunci:

1. Enkripsi plaintext dengan **semua** kunci pertama, catat hasilnya.
2. Dekripsi ciphertext dengan semua kunci kedua.
3. Cari hasil yang sama di kedua daftar.

Seperti dua orang menggali terowongan dari dua ujung dan bertemu di tengah. Pekerjaannya sekitar dua kali DES, bukan DES kuadrat.

Berikutnya: [Kriptanalisis Linear](linear.md).
