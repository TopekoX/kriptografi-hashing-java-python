# Python: RC4 dan WEP

Memperagakan bahaya IV yang terulang.

## RC4

```python
--8<-- "python/wep_rc4.py:rc4"
```

## Menjalankan

```python
--8<-- "python/wep_rc4.py:utama"
```

```bash
python3 wep_rc4.py
```

```text
Uji RC4: BBF316E8D940AF0AD3
c1 XOR c2 = p1 XOR p2 : True
Jika p2 diketahui, p1 : PIN ATM saya 4821
```

Kunci tidak pernah diketahui, tetapi satu pesan yang tertebak sudah membuka pesan lainnya.

??? example "Kode lengkap"
    ```python title="wep_rc4.py"
    --8<-- "python/wep_rc4.py"
    ```

Berikutnya: [Implementasi Java](java-sandi.md).
