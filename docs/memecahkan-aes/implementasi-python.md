# Implementasi Python

Program di halaman ini memakai `aes.py` dari [bab AES](../aes/python-blok.md).

## 1. Mengukur efek longsor

```python
--8<-- "python/aes_longsor.py:dasar"
--8<-- "python/aes_longsor.py:longsor"
```

## 2. Melihat penyebaran per ronde

```python
--8<-- "python/aes_longsor.py:ronde"
```

```python
--8<-- "python/aes_longsor.py:utama"
```

```text
Ubah 1 bit plaintext: 63.3 dari 128 bit berubah
Ubah 1 bit kunci    : 63.9 dari 128 bit berubah

Ronde | byte beda | bit beda
    1 |         4 |       19
    2 |        16 |       64
    3 |        16 |       67
    4 |        16 |       67
    5 |        16 |       69
    6 |        16 |       57
    7 |        16 |       71
    8 |        15 |       57
    9 |        16 |       52
   10 |        16 |       65
```

Perubahan satu bit menjadi 4 byte setelah ronde pertama dan hampir seluruh blok setelah ronde kedua. Selanjutnya jumlah bit yang berbeda berkisar di sekitar separuh.

## 3. Brute force skala kecil

Andaikan hanya **12 bit** kunci yang tidak diketahui.

```python
--8<-- "python/aes_pecahkan.py:cari"
--8<-- "python/aes_pecahkan.py:utama"
```

```text
Kunci ditemukan: kunci-rahasia-AB
Percobaan      : 323
Laju           : 3,858 kunci/detik
Seluruh 2^128  : 2.8e+27 tahun
```

Laju bergantung pada komputer. Yang tidak diketahui cuma 12 bit; kunci asli punya 128 bit.

??? example "Kode lengkap"
    ```python title="aes_longsor.py"
    --8<-- "python/aes_longsor.py"
    ```

    ```python title="aes_pecahkan.py"
    --8<-- "python/aes_pecahkan.py"
    ```

Berikutnya: [Implementasi Java](implementasi-java.md).
