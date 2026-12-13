# Python: Enkripsi

## Konstanta

Kita butuh dua hal: **alfabet** untuk mengubah huruf menjadi angka (indeks), dan **kunci**.

```python
--8<-- "python/caesar.py:alfabet"
```

Berbeda dengan bagian teori, alfabet di sini juga memuat **spasi**, sehingga ukurannya $26 + 1 = 27$ dan spasi ikut dienkripsi. Akibatnya indeks bergeser satu:

```text
Karakter : spasi  A  B  C  ...  X   Y   Z
Indeks   : 0      1  2  3  ...  24  25  26
```

Rumusnya menjadi $(x + n) \bmod 27$. Di kode, angka 27 tidak ditulis langsung, melainkan `len(ALFABET)`.

## Fungsi enkripsi

```python
--8<-- "python/caesar.py:enkripsi"
```

Langkahnya:

1. `ciphertext` dimulai sebagai string kosong.
2. Setiap huruf plaintext diproses satu per satu.
3. `find` mencari indeks huruf di alfabet. Misalnya `ALFABET.find("E")` bernilai 5.
4. Indeks ditambah kunci, lalu diambil modulo ukuran alfabet. Tanpa modulo, indeks bisa melewati batas dan memicu `IndexError`.
5. Huruf pada indeks baru ditambahkan ke `ciphertext`.

Setiap huruf diproses tepat sekali, sehingga waktu jalannya sebanding dengan panjang pesan, atau $O(n)$.

Berikutnya: [Dekripsi](python-dekripsi.md).
