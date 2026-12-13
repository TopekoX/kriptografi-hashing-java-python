# Python: Logaritma Diskret

Satu arah mudah, arah sebaliknya harus dicari.

## Pangkat modular

```python
--8<-- "python/logaritma_diskret.py:pangkat"
```

Python sudah punya `pow(b, c, m)`; fungsi ini memperlihatkan cara kerjanya.

## Brute force

```python
--8<-- "python/logaritma_diskret.py:brute"
```

## Baby-step giant-step

```python
--8<-- "python/logaritma_diskret.py:bsgs"
```

Tulis $c = i \cdot n + j$. Simpan semua $b^j$, lalu loncati per $n$ sampai bertemu. `pow(b, -n, m)` butuh Python 3.8 ke atas.

## Menjalankan

```python
--8<-- "python/logaritma_diskret.py:utama"
```

```bash
python3 logaritma_diskret.py
```

```text
6^7654321 mod 10000019 = 2286711
log_brute_force: c = 7654321, cocok = True
log_baby_giant: c = 7654321, cocok = True
```

Kedua cara menemukan pangkat rahasia `7654321`. Brute force butuh jutaan langkah, baby-step giant-step hanya beberapa ribu.

??? example "logaritma_diskret.py"
    ```python
    --8<-- "python/logaritma_diskret.py"
    ```

Berikutnya: [Implementasi Java](java-prima.md).
