# Memecahkan Cipher di Python

Sekarang penghitung frekuensi dipakai untuk menebak kunci.

## Menebak kunci

```python
--8<-- "python/pecahkan_frekuensi.py:tebak"
```

- `max(frekuensi, key=frekuensi.get)` mengambil huruf dengan jumlah terbesar.
- Secara bawaan, huruf itu diperkirakan berasal dari **A**, cocok untuk bahasa Indonesia.
- `%` menjaga hasil tetap positif.

## Menguji

```python
--8<-- "python/pecahkan_frekuensi.py:utama"
```

File ini memakai `caesar.py` dan `frekuensi.py`, jadi letakkan di folder yang sama.

```bash
python3 pecahkan_frekuensi.py
```

```text
Asumsi spasi, kunci: 9
Asumsi A, kunci    : 8
KRIPTOGRAFI ADALAH ILMU UNTUK MENJAGA KERAHASIAAN
Teks pendek, kunci : 6
```

Tiga pelajaran dari hasil ini:

1. **Asumsi harus sesuai bahasanya.** Di teks ini A (40 kali) lebih sering daripada spasi (32 kali). Menganggap karakter teratas sebagai spasi menghasilkan kunci 9, padahal yang benar 8. Untuk teks bahasa Inggris, asumsi spasi atau E biasanya lebih tepat.
2. **Asumsi yang benar langsung memberi kunci**, tanpa mencoba satu per satu.
3. **Teks pendek menyesatkan.** `ZEBRA ZOO` tidak mewakili pola bahasa, sehingga tebakannya salah.

Jika tebakan meleset, coba huruf perkiraan lain, atau kembali ke [brute force](brute-force.md).

Berikutnya: [Memecahkan Cipher di Java](pecahkan-java.md).
