# Implementasi Python

## Membuat dan memeriksa tag

```python
--8<-- "python/mac.py:periksa"
```

## HMAC dari definisinya

```python
--8<-- "python/mac.py:manual"
```

## Menjalankan

```python
--8<-- "python/mac.py:utama"
```

```bash
python3 mac.py
```

```text
Tag          : 23541c0c0873f19ffa74c5f4fddb0fde1b4fdd00825b2f196ac1e174f1a5b044
Cara manual  : True
Pesan asli   : True
Pesan diubah : False
Kunci salah  : False
```

Di aplikasi nyata, pakai modul `hmac`, bukan tulisan sendiri.

Berikutnya: [Implementasi Java](implementasi-java.md).
