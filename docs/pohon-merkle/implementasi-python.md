# Implementasi Python

## Daun dan simpul

```python
--8<-- "python/pohon_merkle.py:hash"
```

## Membangun pohon

```python
--8<-- "python/pohon_merkle.py:pohon"
```

## Bukti keanggotaan

```python
--8<-- "python/pohon_merkle.py:bukti"
```

## Menjalankan

```python
--8<-- "python/pohon_merkle.py:utama"
```

```bash
python3 pohon_merkle.py
```

```text
Tingkat 0 : 4546c3 2fc0a1 e8059f 713486 f71435
Tingkat 1 : ebcd12 5d58b7 f71435
Tingkat 2 : cfe50b f71435
Tingkat 3 : cabdcc
Panjang bukti : 3
Data asli     : True
Data diubah   : False
Sejuta data, panjang bukti: 20
```

Berikutnya: [Implementasi Java](implementasi-java.md).
