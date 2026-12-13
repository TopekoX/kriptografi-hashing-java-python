# Mengapa Mode Penting

!!! tip "Bahasa sederhananya"
    Kunci yang kuat tidak cukup. Jika cara memakainya salah, **bentuk data asli masih kelihatan**.

Cara paling sederhana, **ECB**, mengenkripsi tiap blok sendiri-sendiri. Akibatnya blok yang sama selalu menghasilkan ciphertext yang sama.

![Gambar asli, hasil ECB, dan hasil CBC](../assets/images/ecb-vs-cbc.png)

*Dari kiri: gambar asli, dienkripsi AES-ECB, dan dienkripsi AES-CBC.*

Pada hasil ECB, bentuk gembok masih terlihat, padahal AES dan kuncinya sama sekali tidak bermasalah. Pada CBC, polanya hilang.

!!! danger
    Jangan memakai ECB untuk data sungguhan.

Di Java, `Cipher.getInstance("AES")` memakai **ECB** secara bawaan. Selalu tulis mode lengkapnya, misalnya `AES/GCM/NoPadding`.

## Penjelasan

**Membaca gambar:** gambar gembok dipecah menjadi banyak blok kecil. Daerah yang warnanya seragam menghasilkan blok yang isinya sama.

| Mode | Blok yang sama menjadi | Akibat |
|---|---|---|
| ECB | Ciphertext yang sama | Garis bentuk masih tampak |
| CBC | Ciphertext yang berbeda | Tampak seperti bintik acak |

Bayangkan hal serupa pada data teks: daftar gaji terenkripsi ECB akan memperlihatkan siapa saja yang gajinya sama, tanpa perlu dibuka.

Berikutnya: [Cara Kerja CBC dan CTR](rinci.md).
