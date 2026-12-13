# Python: Enkripsi dan Dekripsi

```python
--8<-- "python/otp.py:sandi"
```

- `zip` memasangkan setiap huruf dengan angka kuncinya.
- Enkripsi menambah, dekripsi mengurangi. Keduanya berbagi fungsi `_geser`.
- Panjang kunci yang salah atau karakter di luar alfabet **ditolak**, bukan diabaikan. Kalau tidak, `zip` akan memotong pesan tanpa peringatan.

## Menjalankan

```python
--8<-- "python/otp.py:utama"
```

```bash
python3 otp.py
```

Contoh keluaran (berbeda setiap kali):

```text
Plaintext : KRIPTOGRAFI PENTING UNTUK MATA UANG KRIPTO
Kunci     : [20, 8, 24, 21, 7, 2, 26, 14, 2, 25, 16, 18] ...
Ciphertext: DZFJ QFECDYRSRWGDKSSDXEOQHVZDPWJNSZFTZSTUL
Dekripsi  : KRIPTOGRAFI PENTING UNTUK MATA UANG KRIPTO
```

??? example "otp.py"
    ```python
    --8<-- "python/otp.py"
    ```

Berikutnya: [Pengujian](python-pengujian.md).
