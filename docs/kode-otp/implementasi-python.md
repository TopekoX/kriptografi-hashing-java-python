# Implementasi Python

## Dari penghitung ke kode

```python
--8<-- "python/totp.py:hotp"
```

## Berdasarkan waktu

```python
--8<-- "python/totp.py:totp"
```

## Isi kode QR

```python
--8<-- "python/totp.py:qr"
```

## Menjalankan

```python
--8<-- "python/totp.py:utama"
```

```bash
python3 totp.py
```

```text
Uji RFC 6238  : 94287082
Waktu 59      : 287082
Waktu 60      : 359152
Diperiksa 75  : True
Diperiksa 125 : False
otpauth://totp/TokoContoh:ani?secret=GEZDGNBVGY3TQOJQGEZDGNBVGY3TQOJQ&issuer=TokoContoh
Kode sekarang : 6 digit
```

Kode pada detik ke-59 sama dengan kode uji di dokumen standar. Baris terakhir memakai kunci acak.

!!! warning
    Di aplikasi nyata, tambahkan pembatasan percobaan dan tolak kode yang sudah dipakai.

??? example "Kode lengkap"
    ```python title="totp.py"
    --8<-- "python/totp.py"
    ```

Berikutnya: [Implementasi Java](implementasi-java.md).
