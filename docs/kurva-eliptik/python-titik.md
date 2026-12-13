# Python: Operasi Titik

Pustaka bawaan Python tidak menyediakan ECC, jadi operasinya ditulis sendiri.

## Kurva

```python
--8<-- "python/ecc.py:kurva"
```

## Penjumlahan dan penggandaan

```python
--8<-- "python/ecc.py:tambah"
```

## Double-and-add

```python
--8<-- "python/ecc.py:kali"
```

## Kurva yang dipakai

```python
--8<-- "python/ecc.py:daftar"
```

## Menjalankan

```python
--8<-- "python/ecc.py:utama"
```

```bash
python3 ecc.py
```

```text
 1G = (5, 1)
 2G = (6, 3)
 3G = (10, 6)
 4G = (3, 1)
 5G = (9, 16)
 6G = (16, 13)
 7G = (0, 6)
 8G = (13, 7)
 9G = (7, 6)
10G = (7, 11)
11G = (13, 10)
12G = (0, 11)
13G = (16, 4)
14G = (9, 1)
15G = (3, 16)
16G = (10, 11)
17G = (6, 14)
18G = (5, 16)
19G = O
P-256: G pada kurva : True
P-256: nG = O       : True
```

Titik-titiknya tampak acak, dan setelah 19 langkah kembali ke $O$.

Berikutnya: [ECDH](python-ecdh.md).
