# Python: Blockchain Mini

Model sederhana untuk melihat sambungan hash dan *proof of work*.

## Membuat dan menambang blok

```python
--8<-- "python/blockchain_mini.py:blok"
```

## Memeriksa rantai

```python
--8<-- "python/blockchain_mini.py:periksa"
```

## Menjalankan

```python
--8<-- "python/blockchain_mini.py:utama"
```

```bash
python3 blockchain_mini.py
```

```text
Blok 0: nonce=274722  hash=000002116bc15abcf5c3...
Blok 1: nonce=30827   hash=0000c543687739ca635c...
Blok 2: nonce=147112  hash=00007c19df7511f0ff42...
Rantai sah          : True
Setelah data diubah : False
Blok 1 ditambang ulang: False
```

Setelah blok 1 ditambang ulang, rantai **tetap tidak sah**: blok 2 masih menunjuk hash lama. Penyerang harus menambang ulang semua blok sesudahnya.

??? example "Kode lengkap"
    ```python title="blockchain_mini.py"
    --8<-- "python/blockchain_mini.py"
    ```

Berikutnya: [Jabat Tangan Mini](python-tls.md).
