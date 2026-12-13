# Implementasi Python

## Mencari faktor dari periode

```python
--8<-- "python/pasca_kuantum.py:shor"
```

## Tanda tangan Lamport

```python
--8<-- "python/pasca_kuantum.py:lamport"
```

## Enkripsi LWE

```python
--8<-- "python/pasca_kuantum.py:lwe"
```

## Menjalankan

```python
--8<-- "python/pasca_kuantum.py:utama"
```

```bash
python3 pasca_kuantum.py
```

```text
Periode 7 mod 15   : r = 4, faktor 3 dan 5
Periode 3 mod 3233 : r = 260, faktor 53 dan 61
Tanda tangan       : 8192 byte
Awal tanda tangan  : 985b00a56bd1b5115a63f47ff8346aa6
Pesan asli         : True
Pesan diubah       : False
Bocor jika kunci dipakai 2x: 118 dari 256 posisi
Bit terenkripsi    : 32
Dekripsi LWE       : HALO
```

Berikutnya: [Implementasi Java](implementasi-java.md).
