# Implementasi Python

ChaCha20 cukup ringkas untuk ditulis sendiri.

## Quarter round

```python
--8<-- "python/chacha20.py:seperempat"
```

## Blok aliran kunci dan enkripsi

```python
--8<-- "python/chacha20.py:blok"
```

## Menjalankan

```python
--8<-- "python/chacha20.py:utama"
```

```bash
python3 chacha20.py
```

```text
Ciphertext: 6e2e359a2568f98041ba0728dd0d6981e97e7aec1d4360c2
Panjang   : 56 -> 56
Dekripsi  : Ladies and Gentlemen of the class of '99: cipher aliran.
```

Data contohnya mengikuti vektor uji RFC 8439, sehingga awal ciphertext-nya bisa dicocokkan.

Berikutnya: [Implementasi Java](implementasi-java.md).
