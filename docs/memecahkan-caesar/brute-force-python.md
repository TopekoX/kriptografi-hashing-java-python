# Brute Force di Python

Kita memakai kembali `ALFABET` dan `dekripsi` dari [`caesar.py`](../caesar-cipher/python-dekripsi.md). Letakkan kedua file di folder yang sama.

## Mencoba semua kunci

```python
--8<-- "python/bruteforce.py:pecahkan"
```

Kunci tidak menjadi parameter, karena justru itulah yang dicari.

## Menjalankan

```python
--8<-- "python/bruteforce.py:utama"
```

```bash
python3 bruteforce.py
```

Sebagian keluarannya:

```text
Kunci  8: VHUDQJCEHQWHQJCVDDWCIDMDU
Kunci  9: UGTCPIBDGPVGPIBUCCVBHCLCT
Kunci 10: TFSBOHACFOUFOHATBBUAGBKBS
Kunci 11: SERANG BENTENG SAAT FAJAR
Kunci 12: RDQ MFZADMSDMFZR  SZE I Q
Kunci 13: QCPZLEY CLRCLEYQZZRYDZHZP
```

Hanya **kunci 11** yang menghasilkan kalimat bermakna: `SERANG BENTENG SAAT FAJAR`.

??? example "bruteforce.py"
    ```python
    --8<-- "python/bruteforce.py"
    ```

Berikutnya: [Brute Force di Java](brute-force-java.md).
