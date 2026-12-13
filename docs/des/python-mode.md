# Python: Mode dan Padding

## Padding

```python
--8<-- "python/des_mode.py:padding"
```

## ECB

```python
--8<-- "python/des_mode.py:ecb"
```

## CBC

```python
--8<-- "python/des_mode.py:cbc"
```

## Membandingkan

```python
--8<-- "python/des_mode.py:utama"
```

```bash
python3 des_mode.py
```

Contoh keluaran (baris CBC berbeda setiap kali karena IV acak):

```text
ECB: a82f26fbdc92ad1f a82f26fbdc92ad1f a82f26fbdc92ad1f fd2a7b6e769f4905
CBC: 74be178f300eaed3 fe6869eaca1dfd57 6cba1ee05f7005d4 3a21370becc38b7b
Dekripsi: TRANSFERTRANSFERTRANSFER
```

Pesannya `TRANSFER` tiga kali. Pada ECB, tiga blok pertama **identik** dan polanya langsung terlihat. Pada CBC semuanya berbeda.

??? example "des_mode.py"
    ```python
    --8<-- "python/des_mode.py"
    ```

Berikutnya: [Implementasi Java](java-cipher.md).
