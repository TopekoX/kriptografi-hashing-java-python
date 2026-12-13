# Python: Kata Sandi dan Berkas

PBKDF2 tersedia di `hashlib`.

## Menyimpan dan memeriksa

```python
--8<-- "python/sandi_simpan.py:simpan"
```

## Menebak hash polos

```python
--8<-- "python/sandi_simpan.py:kamus"
```

## Sidik jari berkas

```python
--8<-- "python/sandi_simpan.py:berkas"
```

## Menjalankan

```python
--8<-- "python/sandi_simpan.py:utama"
```

```bash
python3 sandi_simpan.py
```

```text
1. SHA-256 polos
   Sandi sama, hash sama : True
   Hasil tebakan         : rahasia
2. PBKDF2 dengan salt
   Sandi sama, hash sama : False
   Sandi benar diterima  : True
   Sandi salah diterima  : False
3. Keutuhan berkas
   SHA-256 : 25dd28f41c11b4e7d439c66d7eef6200...
   Masih sama setelah diubah: False
```

Program membuat berkas `contoh.txt` di folder saat ini.

??? example "Kode lengkap"
    ```python title="sandi_simpan.py"
    --8<-- "python/sandi_simpan.py"
    ```

Berikutnya: [Blockchain Mini](python-blockchain.md).
