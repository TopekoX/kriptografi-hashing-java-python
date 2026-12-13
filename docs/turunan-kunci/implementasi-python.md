# Implementasi Python

## PBKDF2

```python
--8<-- "python/turunan_kunci.py:pbkdf2"
```

## HKDF

```python
--8<-- "python/turunan_kunci.py:hkdf"
```

## scrypt

```python
--8<-- "python/turunan_kunci.py:scrypt"
```

## Menjalankan

```python
--8<-- "python/turunan_kunci.py:utama"
```

```bash
python3 turunan_kunci.py
```

```text
PBKDF2 : ea40f2955e52dbb849263d72d670e0e65702b3ad5f08089e25507501dcabce60
Cocok pustaka: True
HKDF   : 3cb25f25faacd57a90434f64d0362f2a2d2d0a90cf1a5a4c5db02d56ecc4c5bf34007208d5b887185865
Kunci enkripsi: cf4e9d9fd3b3a66d15aba14a6317ebe9
Kunci MAC     : 79b1bf8a2ea16fcaefdf14c0607103ab
Sama          : False
scrypt : 35eaa844df257017f33248320ea5d8777ec7efe3b07ee696fe3b847eb360358c
```

scrypt memerlukan Python yang dibangun dengan OpenSSL 1.1 ke atas.

Berikutnya: [Implementasi Java](implementasi-java.md).
