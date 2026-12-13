# Implementasi Python

## Permutasi Keccak

```python
--8<-- "python/sha3_manual.py:permutasi"
```

## Menyerap dan memeras

```python
--8<-- "python/sha3_manual.py:spons"
```

## Menjalankan

```python
--8<-- "python/sha3_manual.py:utama"
```

```bash
python3 sha3_manual.py
```

```text
SHA3-256(abc) = 3a985da74fe225b2045c172d6bd390bd855f086e3e9d525b46bfe24511431532
Cocok dengan pustaka (0-299 byte): True
Bit berbeda Halo/halo: 131 dari 256
```

Konstanta ronde dan besar putaran dibangkitkan lewat hitungan, sehingga tidak perlu menyalin tabel. Untuk aplikasi nyata pakai `hashlib.sha3_256`.

Berikutnya: [Implementasi Java](implementasi-java.md).
