# Python: Uji Prima Naif

Coba bagi sampai akar bilangan.

## Fungsi

```python
--8<-- "python/prima.py:naif"
```

`isqrt` menghitung akar bulat tanpa galat pecahan. `+ 1` diperlukan agar akarnya ikut dicoba; tanpanya 25 akan dianggap prima.

## Menjalankan

```python
--8<-- "python/prima.py:utama"
```

```bash
python3 prima.py
```

```text
Prima sampai 50: [2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47]
25 komposit
97 prima
6943 komposit
2147483647 prima
```

??? example "prima.py"
    ```python
    --8<-- "python/prima.py"
    ```

Berikutnya: [Fermat dan Miller-Rabin](python-prima-lanjutan.md).
