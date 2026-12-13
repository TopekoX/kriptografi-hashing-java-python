# Python: Enkripsi Satu Blok

## Ekspansi kunci

```python
--8<-- "python/aes.py:kunci"
```

## Operasi pada state

```python
--8<-- "python/aes.py:operasi"
```

## Enkripsi dan dekripsi

```python
--8<-- "python/aes.py:blok"
```

## Menguji

```python
--8<-- "python/aes.py:utama"
```

```bash
python3 aes.py
```

```text
Plaintext : 00112233445566778899aabbccddeeff
Ciphertext: 69c4e0d86a7b0430d8cdb78070b4c55a
Dekripsi  : 00112233445566778899aabbccddeeff
```

Kunci dan plaintext ini adalah contoh resmi pada dokumen standar AES (FIPS 197), jadi ciphertext `69c4...c55a` menandakan implementasinya benar.

??? example "aes.py"
    ```python
    --8<-- "python/aes.py"
    ```

Berikutnya: [Mode dan Padding](python-mode.md).
