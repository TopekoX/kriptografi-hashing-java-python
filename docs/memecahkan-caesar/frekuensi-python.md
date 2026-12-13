# Menghitung Frekuensi di Python

## Fungsi penghitung

```python
--8<-- "python/frekuensi.py:hitung"
```

- *Dictionary* menyimpan pasangan **huruf → jumlah**.
- Semua huruf diisi nol lebih dulu.
- Teks diubah ke huruf besar; karakter di luar alfabet diabaikan.
- Setiap karakter dikunjungi sekali, jadi waktunya $O(n)$.

## Menampilkan sebagai diagram teks

```python
--8<-- "python/frekuensi.py:tampil"
```

`sorted` mengurutkan berdasarkan `item[1]` (jumlah), dan `reverse=True` menaruh yang terbesar di atas.

## Menjalankan

```python
--8<-- "python/frekuensi.py:utama"
```

```text
Teks asli
A      40 ########################################
spasi  32 ################################
N      27 ###########################
I      20 ####################
E      16 ################
M      11 ###########
S      10 ##########
G       9 #########

Setelah dienkripsi dengan kunci 3
D      40 ########################################
C      32 ################################
Q      27 ###########################
L      20 ####################
H      16 ################
P      11 ###########
V      10 ##########
J       9 #########
```

Angkanya **sama persis**, hanya hurufnya yang berganti: A menjadi D, spasi menjadi C, N menjadi Q.

??? tip "Opsional: grafik dengan Matplotlib"
    Setelah `pip install matplotlib`, diagram batang bisa dibuat seperti ini:

    ```python
    import matplotlib.pyplot as plt

    from frekuensi import TEKS, hitung_frekuensi

    data = hitung_frekuensi(TEKS)
    plt.bar(list(data.keys()), list(data.values()))
    plt.show()
    ```

Berikutnya: [Menghitung Frekuensi di Java](frekuensi-java.md).
