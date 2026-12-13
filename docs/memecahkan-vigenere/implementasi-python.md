# Implementasi Python

Program ini memakai `vigenere.py` dan `detektor_bahasa.py` dari bab sebelumnya.

## 1. Mencari jarak pengulangan

```python
--8<-- "python/kasiski.py:jarak"
```

## 2. Menebak panjang kunci

```python
--8<-- "python/kasiski.py:panjang"
```

## 3. Membuat profil bahasa

Profil dipelajari dari `data/teks_acuan.txt`, teks yang **berbeda** dari pesan yang diserang.

```python
--8<-- "python/kasiski.py:profil"
```

## 4. Mencari kandidat huruf kunci

```python
--8<-- "python/kasiski.py:subkunci"
```

## 5. Menggabungkan semuanya

```python
--8<-- "python/kasiski.py:pecahkan"
```

`product(*kandidat)` dari modul `itertools` menghasilkan semua kombinasi.

## 6. Menguji

```python
--8<-- "python/kasiski.py:utama"
```

```bash
python3 kasiski.py
```

```text
Perkiraan panjang kunci: 5
Kandidat huruf ke-1: K T
Kandidat huruf ke-2: U A
Kandidat huruf ke-3: N G
Kandidat huruf ke-4: C W
Kandidat huruf ke-5: I B
Kombinasi yang dicoba: 32
Kunci ditemukan: KUNCI
KEAMANAN DATA ADALAH HAL YANG SANGAT PENTING DALAM DUNIA DIGITAL
```

Kunci `KUNCI` ditemukan tanpa diberitahukan kepada program pemecah, hanya dari 32 percobaan.

??? example "kasiski.py"
    ```python
    --8<-- "python/kasiski.py"
    ```

Berikutnya: [Implementasi Java](implementasi-java.md).
