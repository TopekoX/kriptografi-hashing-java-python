# Python: Menghitung Hash

Modul `hashlib` sudah tersedia di pustaka bawaan.

## Menghitung digest

```python
--8<-- "python/hash_dasar.py:hash"
```

Hash bekerja pada **byte**, sehingga teks harus diubah dulu dengan `encode`.

## Menghitung efek longsor

```python
--8<-- "python/hash_dasar.py:longsor"
```

## Menjalankan

```python
--8<-- "python/hash_dasar.py:utama"
```

```bash
python3 hash_dasar.py
```

```text
1. Panjang keluaran selalu tetap
   md5     : 128 bit  3e8c62b9f06b27137e3a9035c1d680fd...
   sha1    : 160 bit  ed1a30b3ac109fa36b580ea69c067d4f...
   sha256  : 256 bit  0338142cf8f01ebced44d299e5c84bb2...
   sha512  : 512 bit  619b0aab6ed6003a945cd6f565b0c1f6...
   sha3_256: 256 bit  3454bd27c526deb4aff0aa2d743373b1...
2. Deterministik: True
3. Efek longsor
   0338142cf8f01ebced44d299e5c84bb24e16532c5965383e19ad55f582121322
   5f9997abad5a5c9cd9166d9d011396be7c59e1df7e24786ef773ce3e9b24ed7d
   Bit berbeda: 126 dari 256
```

Satu tanda seru saja mengubah 126 dari 256 bit, mendekati separuhnya.

??? example "Kode lengkap"
    ```python title="hash_dasar.py"
    --8<-- "python/hash_dasar.py"
    ```

Berikutnya: [Mencari Tabrakan](python-tabrakan.md).
