# Python: Galois Field dan S-box

Kita menulis AES sendiri agar setiap langkah terlihat, tanpa pustaka tambahan.

!!! danger "Hanya untuk belajar"
    Implementasi buatan sendiri bisa bocor lewat waktu eksekusi (*timing attack*). Untuk aplikasi nyata pakai pustaka kripto terpercaya.

## Perkalian di GF(2⁸)

```python
--8<-- "python/aes.py:gf"
```

## Membangun S-box

```python
--8<-- "python/aes.py:sbox"
```

S-box dihitung dari rumusnya, jadi tidak perlu mengetik tabel 256 angka. `_putar` menggeser bit secara melingkar.

Berikutnya: [Enkripsi Satu Blok](python-blok.md).
