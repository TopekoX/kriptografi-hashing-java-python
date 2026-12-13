# Implementasi Python

## Pemalsuan RSA polos

```python
--8<-- "python/tanda_tangan.py:polos"
```

## Menandatangani dengan PSS

```python
--8<-- "python/tanda_tangan.py:pss"
```

## Memeriksa

```python
--8<-- "python/tanda_tangan.py:verifikasi"
```

## Menjalankan

```python
--8<-- "python/tanda_tangan.py:utama"
```

```bash
python3 tanda_tangan.py
```

```text
Tanda tangan 5 dan 7     : 1044 717
Palsu untuk 35 diterima  : True
Pasangan karangan        : 1793 1234 True
Panjang tanda tangan     : 256 byte
Pesan asli               : True
Pesan diubah             : False
Kunci publik lain        : False
Tanda tangan dua kali sama: False
```

Hasil implementasi ini bisa diverifikasi oleh `RSASSA-PSS` milik Java, dan sebaliknya. Untuk aplikasi nyata tetap gunakan pustaka teruji.

Berikutnya: [Implementasi Java](implementasi-java.md).
