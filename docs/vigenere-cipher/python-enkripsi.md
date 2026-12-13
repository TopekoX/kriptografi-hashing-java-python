# Python: Enkripsi

## Alfabet

```python
--8<-- "python/vigenere.py:alfabet"
```

Seperti pada implementasi Caesar, spasi ikut masuk alfabet. Ukurannya 27, sehingga modulonya 27 dan spasi ikut dienkripsi.

## Memeriksa kunci

```python
--8<-- "python/vigenere.py:kunci"
```

Pemeriksaan ini penting. Tanpanya, karakter kunci di luar alfabet membuat `find` menghasilkan `-1` dan pesan rusak tanpa peringatan.

## Fungsi enkripsi

```python
--8<-- "python/vigenere.py:enkripsi"
```

`posisi_kunci` menunjuk huruf kunci yang sedang dipakai. Ia maju setiap satu huruf diproses, dan kembali ke 0 setelah huruf kunci terakhir.

!!! warning "Kesalahan yang sering terjadi"
    Syarat reset harus `posisi_kunci == len(kunci)`, **bukan** `len(ALFABET)`. Jika keliru, program berhenti dengan `IndexError` saat pesan lebih panjang dari kunci.

Berikutnya: [Dekripsi](python-dekripsi.md).
