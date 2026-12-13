# Python: Jabat Tangan Mini

Gabungan [ECDH](../kurva-eliptik/python-ecdh.md), [ECDSA](../kurva-eliptik/python-ecdsa.md), dan bagian simetris dari [enkripsi hibrida](../rsa/python-hibrida.md).

## Jabat tangan

```python
--8<-- "python/tls_mini.py:jabat"
```

## Mengirim data

```python
--8<-- "python/tls_mini.py:data"
```

## Menjalankan

```python
--8<-- "python/tls_mini.py:utama"
```

```bash
python3 tls_mini.py
```

```text
Kunci sesi sama : True
Server membaca  : GET /saldo
Server palsu    : Server tidak bisa dipercaya
```

!!! warning
    Ini hanya model untuk memahami alurnya, **bukan** TLS. Tidak ada sertifikat, negosiasi, atau pencegahan pengulangan pesan. Di aplikasi nyata pakai pustaka TLS.

??? example "Kode lengkap"
    ```python title="tls_mini.py"
    --8<-- "python/tls_mini.py"
    ```

Berikutnya: [RC4 dan WEP](python-wep.md).
