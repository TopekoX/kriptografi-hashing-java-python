# Python: Pemecah Otomatis

Sekarang brute force digabung dengan detektor bahasa.

```python
--8<-- "python/pecahkan_otomatis.py:pecahkan"
```

```python
--8<-- "python/pecahkan_otomatis.py:utama"
```

File ini memakai `caesar.py` dan `detektor_bahasa.py`.

```bash
python3 pecahkan_otomatis.py
```

```text
Kunci 11: SERANG BENTENG SAAT FAJAR
```

Dari 27 kandidat, hanya satu yang tercetak. Tidak perlu lagi memeriksa dengan mata.

!!! note "Kapan bisa gagal?"
    - Pesan memuat banyak nama, singkatan, atau kata yang tidak ada di kamus: tidak ada hasil.
    - Pesan sangat pendek: beberapa kunci bisa sama-sama lolos.

Berikutnya: [Membaca Kamus di Java](java-kamus.md).
