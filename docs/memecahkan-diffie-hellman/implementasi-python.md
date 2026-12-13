# Implementasi Python

Program di halaman ini memakai `logaritma_diskret.py` dari [bab Aritmetika Modular](../aritmetika-modular/python-logaritma.md).

## 1. Memecahkan parameter kecil

```python
--8<-- "python/dh_pecahkan.py:serang"
--8<-- "python/dh_pecahkan.py:utama"
```

```text
Yang disadap          : A = 8242351 B = 3534073
Rahasia Alice ditemukan: 3141592
Kunci menurut penyadap : 3809571
Kunci asli             : 3809571
```

## 2. Simulasi man in the middle

```python
--8<-- "python/dh_mitm.py:serang"
```

!!! note
    Fungsi `sandi` hanya cipher mainan untuk simulasi. Di aplikasi nyata pakai AES-GCM.

## 3. Menguji pencegahan

```python
--8<-- "python/dh_mitm.py:cek"
```

```bash
python3 dh_pecahkan.py
python3 dh_mitm.py
```

```text
Alice & Mallory berbagi kunci: True
Bob & Mallory berbagi kunci  : True
Mallory membaca : Transfer 100 ke Bob
Bob menerima    : Transfer 900 ke Mallory

Hash   -> nilai palsu diterima: True
HMAC   -> nilai palsu diterima: False
```

Python tidak punya tanda tangan digital di pustaka bawaan, sehingga contoh tanda tangan ada di versi Java.

??? example "Kode lengkap"
    ```python title="dh_pecahkan.py"
    --8<-- "python/dh_pecahkan.py"
    ```

    ```python title="dh_mitm.py"
    --8<-- "python/dh_mitm.py"
    ```

Berikutnya: [Implementasi Java](implementasi-java.md).
