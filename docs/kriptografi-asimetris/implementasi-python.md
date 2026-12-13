# Implementasi Python

Kita buktikan dua hal dengan kode: pertumbuhan jumlah kunci, dan tidak seimbangnya perkalian dengan faktorisasi.

## Jumlah kunci

```python
--8<-- "python/pintu_satu_arah.py:kunci"
```

## Faktorisasi dengan coba bagi

```python
--8<-- "python/pintu_satu_arah.py:faktor"
```

Pencarian cukup sampai $\sqrt{n}$, karena salah satu faktor pasti tidak lebih besar daripada itu.

## Menjalankan

```python
--8<-- "python/pintu_satu_arah.py:utama"
```

```bash
python3 pintu_satu_arah.py
```

```text
       10 orang | simetris           45 | asimetris       20
     1000 orang | simetris       499500 | asimetris     2000
  1000000 orang | simetris 499999500000 | asimetris  2000000

6943 = 53 x 131 | percobaan: 52
  waktu: 0.0000 detik
1022117 = 1009 x 1013 | percobaan: 1008
  waktu: 0.0001 detik
10002200057 = 100003 x 100019 | percobaan: 100002
  waktu: 0.0109 detik
100000980001501 = 10000019 x 10000079 | percobaan: 10000018
  waktu: 1.0894 detik
```

Waktu bergantung pada komputer, tetapi polanya sama: setiap kali **kedua prima bertambah 2 digit**, percobaan menjadi sekitar **100 kali** lebih banyak. Perkaliannya tetap seketika.

Ada algoritma faktorisasi yang jauh lebih pintar daripada coba bagi, tetapi untuk bilangan 2048 bit semuanya masih tidak praktis.

??? example "pintu_satu_arah.py"
    ```python
    --8<-- "python/pintu_satu_arah.py"
    ```

Berikutnya: [Implementasi Java](implementasi-java.md).
