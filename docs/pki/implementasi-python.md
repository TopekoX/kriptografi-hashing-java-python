# Implementasi Python

## Sertifikat dan penerbitan

```python
--8<-- "python/sertifikat.py:sertifikat"
```

## Memeriksa rantai

```python
--8<-- "python/sertifikat.py:periksa"
```

## Menjalankan

```python
--8<-- "python/sertifikat.py:utama"
```

```bash
python3 sertifikat.py
```

```text
Sah              : DITERIMA
Nama lain        : DITOLAK: nama tidak cocok
Tahun 2028       : DITOLAK: kedaluwarsa
Kunci ditukar    : DITOLAK: tanda tangan salah
Diterbitkan server: DITOLAK: penerbit bukan CA yang sah
Akar buatan sendiri: DITOLAK: akar tidak dipercaya
```

Ini **model sederhana**, bukan format X.509. Ia memakai [`tanda_tangan.py`](../tanda-tangan/implementasi-python.md) dan mengasumsikan isian tidak memuat tanda `|`. Pemeriksaan pencabutan tidak disertakan.

Berikutnya: [Implementasi Java](implementasi-java.md).
