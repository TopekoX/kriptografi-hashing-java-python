# Implementasi Python

## Konstanta

```python
--8<-- "python/sha256_manual.py:konstanta"
```

## Padding

```python
--8<-- "python/sha256_manual.py:padding"
```

## Fungsi kompresi

```python
--8<-- "python/sha256_manual.py:kompresi"
```

## Menggabungkan

```python
--8<-- "python/sha256_manual.py:hash"
```

## Melanjutkan hash

```python
--8<-- "python/sha256_manual.py:perpanjang"
```

## Menjalankan

```python
--8<-- "python/sha256_manual.py:utama"
```

```bash
python3 sha256_manual.py
```

```text
K[0] = 428a2f98  H0[0] = 6a09e667
SHA-256(abc) = ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad
Cocok dengan pustaka (0-199 byte): True
Tag baru diterima server: True
```

Untuk aplikasi nyata tetap pakai `hashlib`.

Berikutnya: [Implementasi Java](implementasi-java.md).
