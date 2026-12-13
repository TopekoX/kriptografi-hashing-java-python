# Implementasi Python

## Menyepakati rahasia

```python
--8<-- "python/ujung_ke_ujung.py:sepakat"
```

## Roda gigi

```python
--8<-- "python/ujung_ke_ujung.py:putar"
```

## Mengunci pesan

```python
--8<-- "python/ujung_ke_ujung.py:kunci"
```

## Nomor aman

```python
--8<-- "python/ujung_ke_ujung.py:aman"
```

## Menjalankan

```python
--8<-- "python/ujung_ke_ujung.py:utama"
```

```bash
python3 ujung_ke_ujung.py
```

```text
Rahasia sama   : True
Nomor aman     : 30404 38348
Server melihat 02d514f58a4fd2af  Budi membaca: Halo Budi
Server melihat 669c83f3f0975b4c  Budi membaca: Halo Budi
Server melihat 7a6983b5ff115acb  Budi membaca: Besok jadi?
Kunci berbeda  : True
Paket diubah   : None
Nomor disusupi : 87330 18575
```

Dua pesan `Halo Budi` terlihat berbeda di server, karena kuncinya berbeda.

!!! warning
    Cipher dan prima di sini mainan. Jangan dipakai untuk pesan sungguhan; gunakan pustaka protokol Signal atau yang setara.

??? example "Kode lengkap"
    ```python title="ujung_ke_ujung.py"
    --8<-- "python/ujung_ke_ujung.py"
    ```

Berikutnya: [Implementasi Java](implementasi-java.md).
