# Python: Dekripsi

```python
--8<-- "python/vigenere.py:dekripsi"
```

Satu-satunya perbedaan dengan [enkripsi](python-enkripsi.md) adalah `indeks - geser`.

## Menguji

```python
--8<-- "python/vigenere.py:utama"
```

```bash
python3 vigenere.py
```

```text
Plaintext   : Kriptografi penting untuk mata uang kripto!
Ciphertext  : VLWSBZAEDOTUCHWDCAJIEHGXTKGOWJKOOQPKEELYDI!
Kunci benar : KRIPTOGRAFI PENTING UNTUK MATA UANG KRIPTO!
Kunci salah : IGMRPURDRJJTQCMCQW HSCXWGFXNJEANBLFJS BXRD!
```

Kunci yang salah menghasilkan teks tak bermakna. Pengirim dan penerima harus memakai kunci yang sama.

??? example "vigenere.py"
    ```python
    --8<-- "python/vigenere.py"
    ```

Berikutnya: [Implementasi Java](java-enkripsi.md).
