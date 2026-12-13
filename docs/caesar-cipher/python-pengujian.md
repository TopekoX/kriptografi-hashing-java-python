# Python: Pengujian

## Menjalankan program

```python
--8<-- "python/caesar.py:utama"
```

Blok `if __name__ == "__main__":` menandai titik awal program. Isinya tidak dijalankan jika file ini hanya di-`import`.

```bash
python3 caesar.py
```

```text
Plaintext : Belajar kriptografi itu seru!
Ciphertext: EHODMDUCNULSWRJUDILCLWXCVHUX!
Dekripsi  : BELAJAR KRIPTOGRAFI ITU SERU!
```

Hasil dekripsi berhuruf besar karena cipher ini tidak membedakan huruf besar dan kecil. Di ciphertext, huruf `C` yang sering muncul adalah hasil pergeseran spasi.

## Mencoba berbagai kunci

| Kunci | Yang terjadi |
|---:|---|
| 0 | Ciphertext sama dengan plaintext |
| 1 | Setiap karakter bergeser satu posisi |
| 3 | Kunci klasik |
| 27 | Sama dengan kunci 0, karena $27 \bmod 27 = 0$ |

## Karakter di luar alfabet

`find` mengembalikan **-1** jika karakter tidak ditemukan. Karena itu ada pemeriksaan `if indeks == -1`.

Tanpa pemeriksaan tersebut program tidak error, tetapi datanya **rusak diam-diam**. Tanda `!` dihitung sebagai indeks -1:

- enkripsi: $(-1 + 3) \bmod 27 = 2$, yaitu `B`;
- dekripsi: $(2 - 3) \bmod 27 = 26$, yaitu `Z`.

Jadi `HALO!` akan kembali sebagai `HALOZ`.

## Menambah karakter

Jika tanda baca ingin ikut dienkripsi, tambahkan ke alfabet:

```python
ALFABET = " ABCDEFGHIJKLMNOPQRSTUVWXYZ!?.,"
```

Modulo otomatis mengikuti karena memakai `len(ALFABET)`. Pengirim dan penerima harus memakai alfabet yang **sama persis**.

## Kode lengkap

??? example "caesar.py"
    ```python
    --8<-- "python/caesar.py"
    ```

Berikutnya: [Implementasi Java](java-enkripsi.md).
