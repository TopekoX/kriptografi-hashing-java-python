# Implementasi Python

Program memakai Miller-Rabin dari [`prima_lanjutan.py`](../aritmetika-modular/python-prima-lanjutan.md).

## Pollard rho

```python
--8<-- "python/rsa_pecahkan.py:rho"
```

## Faktorisasi Fermat

```python
--8<-- "python/rsa_pecahkan.py:fermat"
```

## Menghitung kunci privat

```python
--8<-- "python/rsa_pecahkan.py:privat"
```

## Akar pangkat tiga

```python
--8<-- "python/rsa_pecahkan.py:akar"
```

## Menjalankan lima serangan

```python
--8<-- "python/rsa_pecahkan.py:utama"
```

```bash
python3 rsa_pecahkan.py
```

```text
1. Pollard rho: makin besar prima, makin banyak langkah
   prima 16 bit : 332 langkah, benar: True
   prima 24 bit : 2356 langkah, benar: True
   prima 32 bit : 40631 langkah, benar: True
   prima 40 bit : 900880 langkah, benar: True
2. Memecahkan pesan dengan memfaktorkan n
   Pesan  : AMAN?
3. Prima berdekatan, n 2048 bit
   Fermat : True dalam 1 langkah
4. Dua kunci memakai prima yang sama
   FPB(n1, n2) adalah faktornya: True
5. e = 3 tanpa padding
   Pesan  : PIN: 4821
```

??? example "Kode lengkap"
    ```python title="rsa_pecahkan.py"
    --8<-- "python/rsa_pecahkan.py"
    ```

Berikutnya: [Implementasi Java](implementasi-java.md).
