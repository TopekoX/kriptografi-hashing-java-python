# Python: Memuat Kamus dan Menghitung Kata

## Memuat kamus

```python
--8<-- "python/detektor_bahasa.py:muat"
```

- Path dihitung dari lokasi file program (`__file__`), jadi tidak bergantung pada folder tempat perintah dijalankan.
- Setiap baris berisi satu kata. `strip()` membuang karakter baris baru.
- Kamus dimuat **sekali** ke variabel `KAMUS`.

!!! tip "Mengapa `set`, bukan `list`?"
    Mencari di `list` memeriksa elemen satu per satu (*linear search*, $O(n)$). `set` memakai tabel hash, sehingga pencarian rata-rata $O(1)$. Bedanya sangat terasa untuk kamus puluhan ribu kata yang diperiksa berulang kali.

## Menghitung kata yang dikenal

```python
--8<-- "python/detektor_bahasa.py:hitung"
```

`re.findall(r"[A-Z]+", ...)` mengambil setiap deretan huruf. Tanpa langkah ini, `RUMAH.` dengan titik tidak akan cocok dengan `RUMAH` di kamus.

Berikutnya: [Klasifikasi Teks](python-klasifikasi.md).
