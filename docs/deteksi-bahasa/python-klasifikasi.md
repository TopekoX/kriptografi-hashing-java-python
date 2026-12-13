# Python: Klasifikasi Teks

## Menentukan bahasa

```python
--8<-- "python/detektor_bahasa.py:klasifikasi"
```

**Ambang** adalah batas keputusan yang kita tentukan sendiri.

| Ambang | Risiko |
|---|---|
| Terlalu tinggi (misalnya 90%) | Kalimat asli ditolak karena ada nama atau kata yang belum terdaftar |
| Terlalu rendah (misalnya 20%) | Teks acak bisa lolos karena kebetulan cocok satu kata |

Nilai 60% adalah titik tengah yang cukup untuk contoh ini.

## Menguji

```python
--8<-- "python/detektor_bahasa.py:utama"
```

```bash
python3 detektor_bahasa.py
```

```text
 83.3%  true   Saya sedang belajar kriptografi di rumah.
 85.7%  true   Pesan rahasia itu harus dijaga dengan kunci.
  0.0%  false  The quick brown fox jumps over the lazy dog.
  0.0%  false  XQZ PLMK WRTV
```

Dua kalimat Indonesia tidak mencapai 100%, karena `KRIPTOGRAFI` dan `DIJAGA` tidak ada di kamus. Kata berimbuhan seperti *dijaga* terhitung tidak dikenal kecuali didaftarkan. Itulah sebabnya ambang tidak dibuat 100%.

??? example "detektor_bahasa.py"
    ```python
    --8<-- "python/detektor_bahasa.py"
    ```

Berikutnya: [Pemecah Otomatis](python-pecahkan.md).
