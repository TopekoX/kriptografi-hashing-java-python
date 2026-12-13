# Python: Pertukaran Kunci

## Tiga fungsi inti

```python
--8<-- "python/diffie_hellman.py:inti"
```

Kunci rahasia dipilih dengan `secrets`, bukan `random`. Nilai 1 dihindari karena membuat kunci publik sama dengan `g`.

## Memeriksa akar primitif

```python
--8<-- "python/diffie_hellman.py:primitif"
```

## Menjalankan

```python
--8<-- "python/diffie_hellman.py:utama"
```

```bash
python3 diffie_hellman.py
```

```text
Alice mengirim A = 8
Bob mengirim B   = 19
Alice menghitung : 2
Bob menghitung   : 2
Akar primitif 23 : [5, 7, 10, 11, 14, 15, 17, 19, 20, 21]
```

??? example "diffie_hellman.py"
    ```python
    --8<-- "python/diffie_hellman.py"
    ```

Berikutnya: [Ukuran Nyata](python-2048.md).
