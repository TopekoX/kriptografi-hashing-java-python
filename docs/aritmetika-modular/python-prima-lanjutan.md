# Python: Fermat dan Miller-Rabin

`pow(a, e, n)` menghitung pangkat modular dengan cepat. Jangan menulis `a**e % n`: angkanya membengkak.

## Uji Fermat

```python
--8<-- "python/prima_lanjutan.py:fermat"
```

## Uji Miller-Rabin

```python
--8<-- "python/prima_lanjutan.py:millerrabin"
```

## Menjalankan

```python
--8<-- "python/prima_lanjutan.py:utama"
```

```bash
python3 prima_lanjutan.py
```

```text
Basis yang tertipu pada 561, dari 558
  Fermat      : 318
  Miller-Rabin: 8
618970019642690137449562111 -> mungkin prima
162259276829213363391578010288127 -> mungkin prima
1427247692705959880439315947500961989719490561 -> komposit
```

Dari 558 basis, **318** menipu uji Fermat pada 561, tetapi hanya **8** yang menipu Miller-Rabin. Bilangan ratusan bit selesai diuji seketika.

??? example "prima_lanjutan.py"
    ```python
    --8<-- "python/prima_lanjutan.py"
    ```

Berikutnya: [Faktorisasi](python-faktorisasi.md).
