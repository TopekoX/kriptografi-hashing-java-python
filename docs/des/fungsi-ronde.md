# Fungsi Ronde dan S-box

!!! tip "Bahasa sederhananya"
    Fungsi ronde adalah "dapur" DES: setengah data dicampur dengan subkunci, lalu diganti lewat tabel pengganti bernama **S-box**.

Fungsi $f$ mengolah paruh kanan (32 bit) dengan subkunci (48 bit):

```mermaid
flowchart TD
    R[R 32 bit] --> E[Ekspansi E: 48 bit]
    E --> X((XOR))
    K[Subkunci 48 bit] --> X
    X --> S[8 S-box: 32 bit]
    S --> P[Permutasi P: 32 bit]
```

1. **Ekspansi** menyalin sebagian bit agar 32 bit menjadi 48 bit, seukuran subkunci.
2. **XOR** mencampurkan subkunci.
3. **S-box** mengganti setiap 6 bit dengan 4 bit.
4. **Permutasi P** menyebarkan hasilnya.

## S-box

Ada 8 S-box. Masing-masing tabel 4 baris × 16 kolom berisi angka 0–15. Untuk 6 bit masukan:

- bit **pertama dan terakhir** menentukan baris,
- **empat bit tengah** menentukan kolom.

Contoh pada S-box pertama dengan masukan `011000`:

```text
baris = 0 _ _ _ _ 0 = 00   = 0
kolom = _ 1 1 0 0 _ = 1100 = 12
isi S1[0][12]       = 5    = 0101
```

S-box adalah satu-satunya bagian DES yang **tidak linear**. Tanpanya, seluruh cipher bisa dipecahkan dengan aljabar sederhana.

## Contoh ronde pertama

Plaintext `0123456789ABCDEF`, kunci `133457799BBCDFF1` (heksadesimal):

| Langkah | Nilai |
|---|---|
| Setelah IP | `CC00CCFFF0AAF0AA` |
| $L_0$ | `CC00CCFF` |
| $R_0$ | `F0AAF0AA` |
| $K_1$ | `1B02EFFC7072` |
| $E(R_0)$ | `7A15557A1555` |
| $E(R_0) \oplus K_1$ | `6117BA866527` |
| Keluaran S-box | `5C82B597` |
| Setelah P | `234AA9BB` |
| $R_1 = L_0 \oplus$ P | `EF4A6544` |

## Penjelasan

**Empat langkah dengan bahasa sehari-hari:**

| Langkah | Ibaratnya | Mengapa perlu |
|---|---|---|
| Ekspansi | Memfotokopi beberapa bit | Agar ukurannya sama dengan subkunci |
| XOR kunci | Membubuhkan bumbu rahasia | Hasilnya bergantung pada kunci |
| S-box | Menukar lewat kamus sandi | Membuat hubungan yang rumit |
| Permutasi P | Mengocok posisi | Agar pengaruhnya menyebar |

**Cara membaca S-box** dengan `011000`: ambil bit paling kiri dan paling kanan (`0` dan `0`) sebagai nomor baris, empat bit di tengah (`1100`) sebagai nomor kolom. Cari angka pada pertemuannya, yaitu 5. Enam bit masuk, empat bit keluar.

Tabel "contoh ronde pertama" boleh dibaca dari atas ke bawah: tiap baris adalah hasil satu langkah. Angkanya ditulis heksadesimal agar ringkas.

Berikutnya: [Dekripsi](dekripsi.md).
