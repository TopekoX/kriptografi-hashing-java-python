# State dan Alur Ronde

!!! tip "Bahasa sederhananya"
    AES menyusun 16 byte pesan menjadi **kotak 4 × 4**, lalu mengacak kotak itu berulang kali dengan empat gerakan.

## State: matriks 4 × 4

16 byte satu blok disusun menjadi matriks yang disebut **state**, diisi **kolom demi kolom**:

| | Kolom 0 | Kolom 1 | Kolom 2 | Kolom 3 |
|---|---|---|---|---|
| Baris 0 | byte 0 | byte 4 | byte 8 | byte 12 |
| Baris 1 | byte 1 | byte 5 | byte 9 | byte 13 |
| Baris 2 | byte 2 | byte 6 | byte 10 | byte 14 |
| Baris 3 | byte 3 | byte 7 | byte 11 | byte 15 |

Satu kolom (4 byte = 32 bit) disebut **word**.

## Alur enkripsi AES-128

```mermaid
flowchart TD
    P[Plaintext 16 byte] --> A0[AddRoundKey 0]
    A0 --> R[Ronde 1 sampai 9:<br/>SubBytes, ShiftRows,<br/>MixColumns, AddRoundKey]
    R --> L[Ronde 10:<br/>SubBytes, ShiftRows,<br/>AddRoundKey]
    L --> C[Ciphertext 16 byte]
```

Ronde **terakhir tidak memakai MixColumns**.

| Langkah | Fungsi |
|---|---|
| SubBytes | Mengganti tiap byte lewat S-box |
| ShiftRows | Memindahkan byte antarkolom |
| MixColumns | Mencampur 4 byte dalam satu kolom |
| AddRoundKey | XOR dengan kunci ronde |

## Penjelasan

**Mengisi state**, contoh pesan 16 huruf `ABCDEFGHIJKLMNOP`:

| Kolom 0 | Kolom 1 | Kolom 2 | Kolom 3 |
|---|---|---|---|
| A | E | I | M |
| B | F | J | N |
| C | G | K | O |
| D | H | L | P |

Perhatikan urutannya **ke bawah dulu**, baru ke kanan.

**Empat gerakan, ibarat permainan kotak huruf:**

| Gerakan | Ibaratnya |
|---|---|
| SubBytes | Tiap huruf ditukar lewat kamus sandi |
| ShiftRows | Tiap baris digeser |
| MixColumns | Huruf dalam satu kolom dicampur menjadi nilai baru |
| AddRoundKey | Dicampur dengan kunci rahasia |

AES-128 mengulang keempatnya, sehingga setelah beberapa ronde tiap huruf hasil dipengaruhi semua huruf asal.

Berikutnya: [SubBytes](subbytes.md).
