# Python: Dekripsi

Fungsi dekripsi hampir sama dengan [enkripsi](python-enkripsi.md). Bedanya hanya satu: kunci **dikurangkan** dari indeks.

```python
--8<-- "python/caesar.py:dekripsi"
```

`upper()` tidak diperlukan lagi, karena ciphertext hasil fungsi `enkripsi` sudah berhuruf besar.

!!! note "Modulo negatif di Python"
    Jika `indeks - kunci` negatif, operator `%` di Python tetap menghasilkan bilangan positif. Contohnya `(1 - 3) % 27` bernilai `25`.

Berikutnya: [Pengujian](python-pengujian.md).
