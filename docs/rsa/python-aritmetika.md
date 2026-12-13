# Python: Aritmetika RSA

## Algoritma Euclidean

```python
--8<-- "python/rsa_aritmetika.py:fpb"
```

## Invers modular dengan coba semua

```python
--8<-- "python/rsa_aritmetika.py:brute"
```

## Euclidean diperluas

```python
--8<-- "python/rsa_aritmetika.py:diperluas"
```

## Menjalankan

```python
--8<-- "python/rsa_aritmetika.py:utama"
```

```bash
python3 rsa_aritmetika.py
```

```text
FPB(1071, 462) = 21 21
Invers 17 mod 2668 (brute)     : 157
Invers 17 mod 2668 (diperluas) : 157
Invers 6 mod 15                : None
fpb_diperluas(17, 2668)        : (1, 157, -1)
```

!!! tip
    Sejak Python 3.8, `pow(17, -1, 2668)` juga menghitung invers modular.

Berikutnya: [RSA](python-rsa.md).
