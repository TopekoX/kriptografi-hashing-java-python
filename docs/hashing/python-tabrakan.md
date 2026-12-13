# Python: Mencari Tabrakan

Tabrakan SHA-256 penuh mustahil dicari. Agar bisa dicoba, digest-nya **dipotong** menjadi beberapa bit saja.

## Memotong digest

```python
--8<-- "python/hash_tabrakan.py:potong"
```

## Serangan ulang tahun

```python
--8<-- "python/hash_tabrakan.py:tabrakan"
```

## Preimage kedua

```python
--8<-- "python/hash_tabrakan.py:kedua"
```

## Peluang ulang tahun

```python
--8<-- "python/hash_tabrakan.py:peluang"
```

## Menjalankan

```python
--8<-- "python/hash_tabrakan.py:utama"
```

```bash
python3 hash_tabrakan.py
```

```text
1. Paradoks ulang tahun
   10 orang: 11.7%
   23 orang: 50.7%
   50 orang: 97.0%
   70 orang: 99.9%
2. Tabrakan (dua pesan bebas)
   16 bit: 289 percobaan  (pesan-104 = pesan-288)
   24 bit: 3300 percobaan  (pesan-1775 = pesan-3299)
   32 bit: 143013 percobaan  (pesan-7086 = pesan-143012)
   40 bit: 1690953 percobaan  (pesan-1055517 = pesan-1690952)
3. Pesan kedua (satu pesan sudah ditentukan)
   12 bit: 366 percobaan  (pesan-365)
   16 bit: 101081 percobaan  (pesan-101080)
   20 bit: 1690396 percobaan  (pesan-1690395)
```

Bandingkan: tabrakan 40 bit butuh sekitar 1,7 juta percobaan, hampir sama dengan preimage kedua yang hanya **20 bit**. Angka tiap percobaan dipengaruhi keberuntungan, tetapi urutan besarnya mengikuti $2^{d/2}$ dan $2^d$.

??? example "Kode lengkap"
    ```python title="hash_tabrakan.py"
    --8<-- "python/hash_tabrakan.py"
    ```

Berikutnya: [Implementasi Java](java-hash.md).
