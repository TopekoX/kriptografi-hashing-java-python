# Python: Enkripsi Hibrida

Pustaka bawaan Python tidak menyediakan RSA-OAEP maupun AES. Karena itu OAEP ditulis sendiri, dan AES memakai [`aes.py`](../aes/python-blok.md) dari bab AES.

## OAEP

```python
--8<-- "python/rsa_hibrida.py:oaep"
```

## Sisi simetris

AES dijalankan dalam mode **CTR**, lalu hasilnya diberi tag **HMAC** (*encrypt-then-MAC*). Perannya sama dengan AES-GCM.

```python
--8<-- "python/rsa_hibrida.py:simetris"
```

## Mengirim dan menerima

```python
--8<-- "python/rsa_hibrida.py:hibrida"
```

```bash
python3 rsa_hibrida.py
```

```text
Panjang pesan          : 390 byte
Kunci sesi terenkripsi : 256 byte
Pesan diterima utuh    : True
Ciphertext diubah      : Pesan telah diubah
```

??? example "Kode lengkap"
    ```python title="rsa_hibrida.py"
    --8<-- "python/rsa_hibrida.py"
    ```

Berikutnya: [Implementasi Java](java-aritmetika.md).
