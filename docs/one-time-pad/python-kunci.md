# Python: Membuat Kunci

## Alfabet

```python
--8<-- "python/otp.py:alfabet"
```

## Kunci acak

```python
--8<-- "python/otp.py:kunci"
```

- Banyak angka kunci **sama dengan** banyak karakter pesan.
- `secrets.randbelow(27)` menghasilkan 0 sampai 26 dengan peluang sama.
- Variabel `_` menandakan nomor perulangan tidak dipakai.

!!! warning "Bukan modul `random`"
    Dokumentasi Python sendiri menyarankan `secrets` untuk keperluan keamanan. `secrets` adalah CSPRNG, pilihan praktis terbaik untuk belajar. OTP yang murni mensyaratkan sumber acak sejati.

Berikutnya: [Enkripsi dan Dekripsi](python-enkripsi.md).
