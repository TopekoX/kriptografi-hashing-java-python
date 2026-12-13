# Enkripsi Simetris

Pada **enkripsi simetris**, **satu kunci yang sama** dipakai untuk enkripsi dan dekripsi. Karena kunci itu harus dirahasiakan, pendekatan ini juga disebut **kriptografi kunci rahasia** (*secret key* atau *private key cryptosystem*).

![Enkripsi simetris](../assets/images/enkripsi-simetris.svg)

$$
C = E_K(P) \qquad P = D_K(C)
$$

!!! tip "Analogi"
    Seperti gembok dengan satu jenis anak kunci. Alice mengunci kotak, lalu Bob membukanya dengan salinan anak kunci yang sama.

## Cara kerja

1. Alice dan Bob menyepakati kunci rahasia $K$.
2. Alice mengenkripsi pesan dengan $K$.
3. Ciphertext dikirim lewat jaringan. Eve boleh saja menyadapnya.
4. Bob mendekripsi ciphertext dengan $K$ yang sama.

## Contoh kode

Kali ini kuncinya 16 byte yang dibangkitkan secara acak. Perhatikan bahwa kunci yang salah menghasilkan data tak bermakna.

=== "Java"

    ```java title="Simetris.java"
    --8<-- "java/Simetris.java"
    ```

=== "Python"

    ```python title="simetris.py"
    --8<-- "python/simetris.py"
    ```

Contoh keluaran (nilai heksadesimal akan berbeda setiap kali dijalankan):

```text
Kunci         : 282fc9a083c26084e0249746f89f79f0
Ciphertext    : 7c5da8cef0a405f6c076e773c8b149c0180fa2c5a3800fe6
Kunci benar   : Transfer Rp50.000 ke Bob
Kunci salah   : 33d6ad4f035fefc8f4ee2f699c71909c5784a744507be5d8
```

!!! note "Gunakan generator acak yang aman"
    Untuk kunci, pakai `SecureRandom` (Java) atau modul `secrets` (Python). Jangan memakai `java.util.Random` atau modul `random`, karena hasilnya bisa ditebak.

!!! danger "Mengapa contoh ini tidak aman?"
    Kunci yang diulang menimbulkan pola. Jika penyerang tahu sebagian isi pesan, ia bisa menghitung bagian kunci yang dipakai. Selain itu, contoh ini tidak bisa mendeteksi ciphertext yang diubah.

## Algoritma simetris

| Algoritma | Ukuran kunci | Status |
|---|---|---|
| Caesar cipher | 26 kemungkinan | Sejarah; mudah dipecahkan |
| Vigenère cipher | Sepanjang kata kunci | Sejarah; bisa dipecahkan |
| DES | 56 bit | Usang; bisa di-*brute force* |
| AES | 128, 192, 256 bit | Standar saat ini |

Kelebihan utama enkripsi simetris adalah **sangat cepat**, sehingga cocok untuk data besar.

## Kelemahan

### 1. Pertukaran kunci

Sebelum berkomunikasi, Alice dan Bob harus sama-sama memiliki $K$. Bagaimana mengirimnya? Jika dikirim lewat jaringan yang disadap, Eve ikut mendapatkannya.

```mermaid
sequenceDiagram
    participant Alice
    participant Eve
    participant Bob
    Alice->>Bob: Ini kunci rahasia kita: K
    Note over Eve: Eve menyalin K
    Alice->>Bob: Ciphertext
    Note over Eve: Eve membuka pesan dengan K
```

Salah satu solusinya adalah **algoritma Diffie-Hellman**, yang memungkinkan dua pihak membentuk kunci bersama lewat saluran terbuka tanpa pernah mengirim kunci itu. Diffie-Hellman tetap perlu digabung dengan autentikasi agar tidak diserang penengah (*man-in-the-middle*).

### 2. Jumlah kunci

Agar setiap pasangan bisa berkomunikasi secara privat, tiap pasangan memerlukan kunci sendiri. Untuk $n$ pengguna:

$$
\text{jumlah kunci} = \frac{n(n-1)}{2}
$$

| Pengguna | Kunci yang dibutuhkan |
|---:|---:|
| 2 | 1 |
| 6 | 15 |
| 100 | 4.950 |
| 1.000 | 499.500 |
| 1.000.000 | 499.999.500.000 |

Jumlahnya tumbuh secara kuadratik. Di jaringan besar, membagikan dan menjaga kunci sebanyak itu sangat merepotkan.

## Ringkasan

- Satu kunci untuk enkripsi dan dekripsi.
- Cepat dan kuat jika memakai algoritma modern seperti AES.
- Masalahnya ada pada pertukaran dan banyaknya kunci.

Berikutnya: [Enkripsi Asimetris](enkripsi-asimetris.md), pendekatan yang menjawab kedua masalah tersebut.
