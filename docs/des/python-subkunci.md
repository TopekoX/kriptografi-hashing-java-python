# Python: Bit dan Subkunci

Kita menulis DES sendiri agar setiap langkah terlihat, tanpa pustaka tambahan.

!!! danger "Hanya untuk belajar"
    Kode buatan sendiri rentan terhadap serangan yang tidak tampak dari keluarannya. Di aplikasi nyata pakai pustaka kripto terpercaya, dengan AES.

Tabel-tabel resmi (IP, E, P, PC1, PC2, S-box) disimpan di `des_tabel.py`.

## Permutasi dan geser

```python
--8<-- "python/des.py:dasar"
```

Blok disimpan sebagai bilangan bulat. `>>` mengambil satu bit, `<<` menambahkannya ke hasil.

## Subkunci

```python
--8<-- "python/des.py:kunci"
```

??? example "des_tabel.py"
    ```python
    --8<-- "python/des_tabel.py"
    ```

Berikutnya: [Enkripsi Satu Blok](python-blok.md).
