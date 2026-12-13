# Python: ECDSA

## Membuat tanda tangan

```python
--8<-- "python/ecdsa.py:tanda"
```

## Memeriksa

```python
--8<-- "python/ecdsa.py:periksa"
```

## Menjalankan

```python
--8<-- "python/ecdsa.py:utama"
```

```bash
python3 ecdsa.py
```

```text
Pesan asli          : True
Pesan diubah        : False
Kunci publik lain   : False
Tanda tangan ulang sama: False
```

Baris terakhir bernilai `False` karena $k$ acak: pesan yang sama menghasilkan tanda tangan berbeda, dan keduanya sah.

!!! warning
    Kode ini untuk belajar. Waktu jalannya bergantung pada kunci, sehingga jangan dipakai di aplikasi nyata.

??? example "Kode lengkap"
    ```python title="ecdsa.py"
    --8<-- "python/ecdsa.py"
    ```

Berikutnya: [Implementasi Java](java-titik.md).
