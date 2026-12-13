# Python: Mode dan Padding

[Mode operasi](../des/mode-padding.md) pada AES sama seperti pada DES. Bedanya, blok dan IV sekarang **16 byte**, dan paddingnya disebut PKCS#7.

```python
--8<-- "python/aes_mode.py:padding"
--8<-- "python/aes_mode.py:mode"
--8<-- "python/aes_mode.py:utama"
```

```bash
python3 aes_mode.py
```

Contoh keluaran (CBC berbeda setiap kali):

```text
ECB:
  78b0d3341ed6c593865f89d4a198f07f
  78b0d3341ed6c593865f89d4a198f07f
  bdc5cc8de2264d25da6ea4411ac6a9d0
CBC:
  0b3bba25166c0a16d712942eb056c16b
  baef222acd686da71ac0ef46706c5aeb
  76838f7f811f3eafd54940dbdec95d3c
Dekripsi: TRANSFER 1000000TRANSFER 1000000
```

Dua blok pertama pada ECB **identik**, karena pesannya memang berulang. CBC menyembunyikannya. Blok ketiga adalah blok padding.

??? example "aes_mode.py"
    ```python
    --8<-- "python/aes_mode.py"
    ```

Berikutnya: [Implementasi Java](java-cipher.md).
