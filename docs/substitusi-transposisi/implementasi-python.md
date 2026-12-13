# Implementasi Python

Program memakai alfabet dari [`caesar.py`](../caesar-cipher/python-enkripsi.md).

## Substitusi

```python
--8<-- "python/substitusi_transposisi.py:substitusi"
```

## Transposisi

```python
--8<-- "python/substitusi_transposisi.py:transposisi"
```

## Menjalankan

```python
--8<-- "python/substitusi_transposisi.py:utama"
```

```bash
python3 substitusi_transposisi.py
```

```text
Alfabet asal : ABCDEFGHIJKLMNOPQRSTUVWXYZ
Alfabet sandi: RAHSIBCDEFGJKLMNOPQTUVWXYZ
Substitusi   : QIPRLC AILTILC QRRT BRFRP
Dibuka       : SERANG BENTENG SAAT FAJAR
Transposisi  : AEGTANN  RSGTSFRBNAJE EAA
Dibuka       : SERANG BENTENG SAAT FAJAR
Huruf sama   : True
Kunci substitusi: 26! = 403291461126605635584000000
```

Berikutnya: [Implementasi Java](implementasi-java.md).
