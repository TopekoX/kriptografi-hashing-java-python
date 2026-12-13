# Implementasi Python

## Kunci, enkripsi, dekripsi

```python
--8<-- "python/elgamal.py:dasar"
```

## Menyerang k yang terulang

```python
--8<-- "python/elgamal.py:k_ulang"
```

## Menjalankan

```python
--8<-- "python/elgamal.py:utama"
```

```bash
python3 elgamal.py
```

```text
Kunci publik h : 132
Ciphertext     : 29 375
Dekripsi       : 100
c2 dikali 2    : 200
Pesan kedua    : 331
Panjang prima  : 2048 bit
Dekripsi       : Rapat pukul tujuh
Dua ciphertext sama? False
```

Parameter 2048 bit diambil dari [`dh_parameter.py`](../diffie-hellman/python-2048.md).

Berikutnya: [Implementasi Java](implementasi-java.md).
