# Python: RSA

Program ini memakai `rsa_aritmetika.py` dan fungsi Miller-Rabin dari [`prima_lanjutan.py`](../aritmetika-modular/python-prima-lanjutan.md).

## Mencari prima acak

```python
--8<-- "python/rsa_dasar.py:prima"
```

Gunakan modul `secrets`, bukan `random`. Angka dari `random` bisa ditebak.

## Membuat kunci

```python
--8<-- "python/rsa_dasar.py:kunci"
```

## Enkripsi dan dekripsi

Seluruh pesan diubah menjadi **satu** bilangan besar.

```python
--8<-- "python/rsa_dasar.py:enkripsi"
```

## Menjalankan

```python
--8<-- "python/rsa_dasar.py:utama"
```

```bash
python3 rsa_dasar.py
```

```text
Kecil: 'H' = 72 -> c = 927 -> H
Panjang n (bit): 2048
Hasil dekripsi : Rapat pukul tujuh di ruang biasa
Deterministik  : True
```

Baris terakhir menunjukkan RSA polos bersifat deterministik.

??? example "Kode lengkap"
    ```python title="rsa_dasar.py"
    --8<-- "python/rsa_dasar.py"
    ```

Berikutnya: [Enkripsi Hibrida](python-hibrida.md).
