# Implementasi Python

## Kunci dan sidik jari

```python
--8<-- "python/ssh_mini.py:kunci"
```

## Tanda tangan

```python
--8<-- "python/ssh_mini.py:tanda"
```

## Mengenali server

```python
--8<-- "python/ssh_mini.py:klien"
```

## Masuk dengan kunci

```python
--8<-- "python/ssh_mini.py:masuk"
```

## Menjalankan

```python
--8<-- "python/ssh_mini.py:utama"
```

```bash
python3 ssh_mini.py
```

```text
Sambungan 1     : baru, dicatat
Sambungan 2     : dikenal
Server ditukar  : BERUBAH, batalkan
Ani masuk       : True
Kunci asing     : False
Tanpa privat Ani: False
Cap lama dipakai: False
```

Server yang kuncinya ditukar langsung dikenali, dan hanya pemegang kunci privat Ani yang bisa masuk.

!!! warning
    Ini model alur masuk, **bukan** protokol SSH: tidak ada enkripsi sambungan.

??? example "Kode lengkap"
    ```python title="ssh_mini.py"
    --8<-- "python/ssh_mini.py"
    ```

Berikutnya: [Implementasi Java](implementasi-java.md).
