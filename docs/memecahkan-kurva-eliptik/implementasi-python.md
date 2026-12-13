# Implementasi Python

Program memakai [`ecc.py`](../kurva-eliptik/python-titik.md) dan [`ecdsa.py`](../kurva-eliptik/python-ecdsa.md).

## Baby-step giant-step pada kurva

```python
--8<-- "python/ecc_pecahkan.py:bsgs"
```

## Menghitung kunci privat dari k

```python
--8<-- "python/ecc_pecahkan.py:privat"
```

## k terulang

```python
--8<-- "python/ecc_pecahkan.py:ulang"
```

## k bisa ditebak

```python
--8<-- "python/ecc_pecahkan.py:tebak"
```

## Menjalankan tiga serangan

```python
--8<-- "python/ecc_pecahkan.py:utama"
```

```bash
python3 ecc_pecahkan.py
```

```text
1. Kunci privat terlalu kecil
   20 bit: 1805 langkah, ketemu: True
   24 bit: 7172 langkah, ketemu: True
   28 bit: 28673 langkah, ketemu: True
   32 bit: 114689 langkah, ketemu: True
2. Nilai k dipakai dua kali
   Kunci privat bocor: True
3. Nilai k bisa ditebak
   k = 7777, kunci privat bocor: True
```

??? example "Kode lengkap"
    ```python title="ecc_pecahkan.py"
    --8<-- "python/ecc_pecahkan.py"
    ```

Berikutnya: [Implementasi Java](implementasi-java.md).
