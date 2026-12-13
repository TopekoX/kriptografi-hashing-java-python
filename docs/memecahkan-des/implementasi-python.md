# Implementasi Python

Program di halaman ini memakai `des.py` dan `des_tabel.py` dari [bab DES](../des/python-blok.md).

## 1. Brute force skala kecil

Mencoba $2^{56}$ kunci tidak mungkin di laptop. Kita andaikan penyerang sudah tahu 6 dari 8 byte kunci. Sisa 2 byte berisi 14 bit efektif.

```python
--8<-- "python/des_pecahkan.py:cari"
```

```python
--8<-- "python/des_pecahkan.py:utama"
```

```text
Kunci ditemukan : KUNCI-XZ
Percobaan       : 5678
Sama dengan asli: True
Laju            : 3,607 kunci/detik
Seluruh 2^56    : 633,422 tahun
```

Laju dan perkiraan waktunya bergantung pada komputer. Setiap **tambahan 1 bit** kunci menggandakan waktu.

!!! note "Bit parity"
    Bit terakhir tiap byte kunci diabaikan DES. Jadi kunci yang ditemukan bisa berbeda byte dari kunci asli, tetapi hasil enkripsinya sama persis.

## 2. Mengukur ketidaklinearan S-box

```python
--8<-- "python/des_sbox.py:sbox"
--8<-- "python/des_sbox.py:linear"
--8<-- "python/des_sbox.py:diferensial"
--8<-- "python/des_sbox.py:utama"
```

```text
Linear S5     : 12 dari 64
Selisih S1    : [0, 8, 16, 6, 2, 0, 0, 12, 6, 0, 0, 0, 0, 8, 0, 6]
Paling sering : 2 sebanyak 16
```

Daftar `Selisih S1` adalah banyaknya kemunculan tiap $\Delta Y$ dari 0 sampai 15.

??? example "Kode lengkap"
    ```python title="des_pecahkan.py"
    --8<-- "python/des_pecahkan.py"
    ```

    ```python title="des_sbox.py"
    --8<-- "python/des_sbox.py"
    ```

Berikutnya: [Implementasi Java](implementasi-java.md).
