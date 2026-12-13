# Implementasi Python

## Brute force

```python
--8<-- "python/serang_hash.py:brute"
```

## Kamus

```python
--8<-- "python/serang_hash.py:kamus"
```

## Tabel pelangi

```python
--8<-- "python/serang_hash.py:pelangi"
```

## Menjalankan

```python
--8<-- "python/serang_hash.py:utama"
```

```bash
python3 serang_hash.py
```

```text
Brute force : kopi, percobaan ke-185623
Kamus       : Rahasia
Dengan salt : None
Salt bocor  : Rahasia
Rantai      : 600 rantai, ujung berbeda: 253
Tabel       : 0042 -> 0042
Tabel       : 1234 -> 1234
Tabel       : 8080 -> 8080
Cakupan     : 167 dari 200 contoh
```

Serangan *length extension* ada di [`sha256_manual.py`](../sha256/implementasi-python.md):

```python
--8<-- "python/sha256_manual.py:serang"
```

Berikutnya: [Implementasi Java](implementasi-java.md).
