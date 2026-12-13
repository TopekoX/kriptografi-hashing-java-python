# Implementasi Python

## Base64URL

```python
--8<-- "python/token_jwt.py:base64"
```

## Membuat token

```python
--8<-- "python/token_jwt.py:buat"
```

## Memeriksa token

```python
--8<-- "python/token_jwt.py:periksa"
```

## Menebak kunci lemah

```python
--8<-- "python/token_jwt.py:serang"
```

## Menjalankan

```python
--8<-- "python/token_jwt.py:utama"
```

```bash
python3 token_jwt.py
```

```text
Token : eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJhbmkiLCJwZXJhbiI6InBlbGFuZ2dhbiIsImV4cCI6MjAwMH0.ARrZ8x3XITLeiBnOC292gV8ahPLlN2D-ozlJdU3p4Vs
Isi   : {"sub":"ani","peran":"pelanggan","exp":2000}
Asli            : sah
Lewat waktu     : kedaluwarsa
Isi diubah      : tanda tidak cocok
Algoritma none  : tanda tidak cocok
Kunci ditemukan : rahasia123
```

Perubahan isi dan algoritma `none` ditolak, tetapi kunci `rahasia123` langsung tertebak.

!!! warning
    Hanya untuk belajar. Di aplikasi nyata pakai pustaka JWT yang teruji dan kunci acak minimal 32 byte.

??? example "Kode lengkap"
    ```python title="token_jwt.py"
    --8<-- "python/token_jwt.py"
    ```

Berikutnya: [Implementasi Java](implementasi-java.md).
