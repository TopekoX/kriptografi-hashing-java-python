# Python: Enkripsi Satu Blok

## S-box

```python
--8<-- "python/des.py:sbox"
```

## Fungsi ronde dan Feistel

```python
--8<-- "python/des.py:ronde"
```

## Enkripsi dan dekripsi

```python
--8<-- "python/des.py:blok"
```

## Menguji

```python
--8<-- "python/des.py:utama"
```

```bash
python3 des.py
```

```text
Plaintext : 0123456789ABCDEF
Ciphertext: 85E813540F0AB405
Dekripsi  : 0123456789ABCDEF
```

Pasangan kunci dan plaintext ini sering dipakai sebagai contoh. Ciphertext `85E813540F0AB405` menandakan tabel dan langkahnya benar.

??? example "des.py"
    ```python
    --8<-- "python/des.py"
    ```

Berikutnya: [Mode dan Padding](python-mode.md).
