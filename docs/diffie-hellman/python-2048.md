# Python: Ukuran Nyata

Kita pakai grup standar **ffdhe2048** (RFC 7919), disimpan di `dh_parameter.py`. Fungsinya sama persis dengan sebelumnya, hanya angkanya 2048 bit.

## Dari rahasia bersama ke kunci AES

```python
--8<-- "python/dh_2048.py:kunci_aes"
```

Rahasia bersama adalah bilangan dengan struktur matematis, jadi tidak dipakai mentah-mentah. Ia dilewatkan ke fungsi turunan kunci. Di sini cukup SHA-256; protokol nyata memakai HKDF.

## Menjalankan

```python
--8<-- "python/dh_2048.py:utama"
```

```bash
python3 dh_2048.py
```

Contoh keluaran (kuncinya berbeda setiap kali):

```text
Panjang prima : 2048 bit
Kunci Alice   : dc2f355057059b3b7927812ff9367e24f290f5732ef583e9693765b71987d62b
Kunci Bob     : dc2f355057059b3b7927812ff9367e24f290f5732ef583e9693765b71987d62b
Sama          : True
```

??? example "Kode lengkap"
    ```python title="dh_2048.py"
    --8<-- "python/dh_2048.py"
    ```

    ```python title="dh_parameter.py"
    --8<-- "python/dh_parameter.py"
    ```

Berikutnya: [Implementasi Java](java-dasar.md).
