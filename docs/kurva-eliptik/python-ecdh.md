# Python: ECDH

```python
--8<-- "python/ecdh.py:ecdh"
```

```python
--8<-- "python/ecdh.py:utama"
```

```bash
python3 ecdh.py
```

```text
Kurva kecil: A = (10, 6)  B = (7, 6)
  Alice: (13, 7)   Bob: (13, 7)
P-256: kunci sama  : True
P-256: panjang     : 32 byte
Titik palsu (1, 1) : Kunci publik tidak sah
```

??? example "Kode lengkap"
    ```python title="ecdh.py"
    --8<-- "python/ecdh.py"
    ```

Berikutnya: [ECDSA](python-ecdsa.md).
