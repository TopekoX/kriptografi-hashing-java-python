# Implementasi Python

Program di halaman ini memakai `otp.py` dan `detektor_bahasa.py` dari bab sebelumnya.

## 1. Mencoba semua kunci

Untuk pesan 3 karakter ada $27^3 = 19.683$ kunci, masih bisa dicoba semuanya.

```python
--8<-- "python/otp_semua_kunci.py:coba"
```

```python
--8<-- "python/otp_semua_kunci.py:utama"
```

```text
Ciphertext        : NVE
Hasil berbeda     : 19683
Kata 3 huruf      : 20 dari 20
Contoh            : ADA AIR AKU APA DAN DIA DUA HAL
```

**Setiap** kata 3 huruf di kamus muncul. Kata asli `IBU` tidak istimewa dibanding yang lain.

## 2. Menyerang kunci dari seed lemah

```python
--8<-- "python/otp_seed_lemah.py:kunci"
```

```python
--8<-- "python/otp_seed_lemah.py:serang"
```

```python
--8<-- "python/otp_seed_lemah.py:utama"
```

```text
Ciphertext: TXSZHERCRLKHDWZFYEYTOAGCTRCJOSHAUWPDLZN
Seed 4271: PESAN RAHASIA HARUS DIJAGA DENGAN KUNCI
```

Pesan 39 karakter seharusnya punya $27^{39}$ kunci, tetapi cukup 10.000 percobaan.

## 3. Menyerang kunci yang dipakai ulang

```python
--8<-- "python/otp_kunci_ulang.py:selisih"
```

```python
--8<-- "python/otp_kunci_ulang.py:utama"
```

```text
Posisi 0: KIRIM B
Posisi 1: WEZ GIP
Posisi 2: SMQUPWJ
Posisi 3:  DKCCQU
Posisi 4: RYTQXAC
Posisi 5: LGGKHJ 
Posisi 6: UUAVQGK
Posisi 7: HOLDNR 
Posisi 8: BZUAYGS
Posisi 9: MHRLNZS
```

Hanya **posisi 0** yang terbaca: `KIRIM B`. Jadi pesan pertama diawali `SERANG ` dan pesan kedua diawali `KIRIM B`. Penyerang lalu menebak lanjutannya (misalnya `KIRIM BEKAL`) untuk membuka pesan pertama lebih jauh, bergantian.

??? example "Kode lengkap"
    ```python title="otp_semua_kunci.py"
    --8<-- "python/otp_semua_kunci.py"
    ```

    ```python title="otp_seed_lemah.py"
    --8<-- "python/otp_seed_lemah.py"
    ```

    ```python title="otp_kunci_ulang.py"
    --8<-- "python/otp_kunci_ulang.py"
    ```

Berikutnya: [Implementasi Java](implementasi-java.md).
