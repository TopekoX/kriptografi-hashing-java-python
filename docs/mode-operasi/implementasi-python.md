# Implementasi Python

CFB, OFB, dan CTR ditulis di atas [`aes.py`](../aes/python-blok.md); CBC diambil dari [`aes_mode.py`](../aes/python-mode.md).

## CFB

```python
--8<-- "python/mode_operasi.py:cfb"
```

## OFB

```python
--8<-- "python/mode_operasi.py:ofb"
```

## CTR

```python
--8<-- "python/mode_operasi.py:ctr"
```

## Mengubah ciphertext

```python
--8<-- "python/mode_operasi.py:ubah"
```

## Menjalankan

```python
--8<-- "python/mode_operasi.py:utama"
```

```bash
python3 mode_operasi.py
```

```text
CFB: 52679d0bea7b95a309a982b25e79d31a
OFB: 52679d0bea7b95a309a982b25e79d31a
CTR: 52679d0bea7b95a309a982b25e79d31a
CBC: c6f900b9413340c38f989453d398cfb5
CTR dibuka: KIRIM UANG 100 RIBU KE REKENING BUDI
Mengubah ciphertext:
  CTR     : KIRIM UANG 999 RIBU KE REKENING BUDI
  CBC (IV): KIRIM UANG 999 RIBU KE REKENING BUDI
```

Blok pertama CFB, OFB, dan CTR sama, karena ketiganya meng-XOR blok pertama dengan $E(IV)$. Perbedaannya mulai dari blok kedua.

Berikutnya: [Implementasi Java](implementasi-java.md).
