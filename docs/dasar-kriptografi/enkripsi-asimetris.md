# Enkripsi Asimetris

**Enkripsi asimetris** atau **kriptografi kunci publik** memakai **sepasang kunci** yang berbeda tetapi berhubungan secara matematis:

- **Public key**: boleh diketahui siapa saja; dipakai untuk **mengenkripsi**.
- **Private key**: hanya disimpan pemiliknya; dipakai untuk **mendekripsi**.

![Enkripsi asimetris](../assets/images/enkripsi-asimetris.svg)

$$
C = E_{\text{publik}}(P) \qquad P = D_{\text{private}}(C)
$$

!!! tip "Analogi"
    Bob membagikan gembok terbuka kepada siapa saja. Alice memasukkan surat ke kotak lalu menutup gembok itu. Setelah tertutup, hanya Bob yang punya anak kuncinya.

## Cara kerja

```mermaid
sequenceDiagram
    participant Alice
    participant Bob
    Note over Bob: Membuat pasangan kunci
    Bob->>Alice: Public key Bob (tidak rahasia)
    Note over Alice: Enkripsi dengan public key Bob
    Alice->>Bob: Ciphertext
    Note over Bob: Dekripsi dengan private key Bob
```

Private key **tidak pernah dikirim** ke mana pun. Itulah keunggulan utamanya.

## Bisakah private key dihitung dari public key?

Kedua kunci memang berhubungan, jadi secara teori bisa. Namun dengan ukuran kunci yang memadai, perhitungannya butuh waktu yang jauh melampaui kemampuan komputer saat ini. Pada **RSA**, misalnya, keamanannya bertumpu pada sulitnya memfaktorkan bilangan yang sangat besar. Mengalikan dua bilangan prima itu mudah, mencari kembali keduanya dari hasil kalinya sangat sulit.

!!! note
    Komputer kuantum berskala besar, jika kelak terwujud, dapat memecahkan RSA dan *elliptic curve*. Karena itu algoritma *post-quantum* sedang mulai diterapkan.

## Contoh: RSA mini

Kita memakai bilangan sangat kecil agar setiap langkah bisa dihitung sendiri.

| Langkah | Perhitungan | Hasil |
|---|---|---|
| Pilih dua bilangan prima | $p, q$ | 61, 53 |
| Hitung modulus | $n = p \times q$ | 3233 |
| Hitung $\varphi$ | $(p-1)(q-1)$ | 3120 |
| Pilih eksponen publik | $e$, relatif prima dengan $\varphi$ | 17 |
| Hitung eksponen private | $e \cdot d \equiv 1 \pmod{\varphi}$ | 2753 |

Enkripsi dan dekripsi pesan $m = 65$:

$$
c = m^e \bmod n = 65^{17} \bmod 3233 = 2790
$$

$$
m = c^d \bmod n = 2790^{2753} \bmod 3233 = 65
$$

=== "Java"

    ```java title="RsaMini.java"
    --8<-- "java/RsaMini.java"
    ```

=== "Python"

    ```python title="rsa_mini.py"
    --8<-- "python/rsa_mini.py"
    ```

Keluaran:

```text
Public key : (e=17, n=3233)
Private key: (d=2753, n=3233)
Plaintext  : 65
Ciphertext : 2790
Dekripsi   : 65
```

!!! danger "Jangan dipakai sungguhan"
    RSA nyata memakai modulus minimal 2048 bit dan skema *padding* seperti OAEP.

## Jumlah kunci

Setiap orang cukup punya satu pasang kunci, berapa pun lawan bicaranya.

![Perbandingan jumlah kunci untuk enam pengguna](../assets/images/jumlah-kunci.svg)

Untuk 1.000 pengguna: simetris butuh 499.500 kunci, asimetris cukup 1.000 pasang.

## Tantangan baru: keaslian public key

Bagaimana Alice tahu bahwa public key itu benar milik Bob? Eve bisa saja menukarnya dengan miliknya. Karena itu di web dipakai **sertifikat digital** yang ditandatangani oleh *Certificate Authority* (CA).

## Perbandingan

| Aspek | Simetris | Asimetris |
|---|---|---|
| Kunci | Satu, rahasia | Sepasang: publik dan private |
| Kecepatan | Sangat cepat | Jauh lebih lambat |
| Ukuran data | Cocok untuk data besar | Hanya untuk data kecil |
| Distribusi kunci | Sulit | Public key bisa disebar terbuka |
| Contoh | AES | RSA, kriptografi *elliptic curve* |

## Digabung: enkripsi hibrida

Dalam praktik, keduanya dipakai bersama. Kriptografi asimetris dipakai untuk menyepakati atau mengirim kunci sementara, lalu data dienkripsi dengan algoritma simetris yang cepat. HTTPS bekerja dengan pola ini.

```mermaid
flowchart LR
    A[Asimetris: sepakati kunci sesi] --> B[Simetris: enkripsi data dengan kunci sesi]
```

## Ringkasan

- Public key untuk mengenkripsi, private key untuk mendekripsi.
- Private key tidak perlu dipertukarkan.
- Lebih lambat, sehingga biasanya digabung dengan enkripsi simetris.

Berikutnya: [Kuis](kuis.md).
