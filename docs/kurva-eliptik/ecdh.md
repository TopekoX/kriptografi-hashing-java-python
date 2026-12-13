# ECDH: Pertukaran Kunci

!!! tip "Bahasa sederhananya"
    ECDH sama dengan [Diffie-Hellman](../diffie-hellman/index.md), hanya "memangkatkan" diganti dengan "menjumlahkan titik berulang".

**ECDH** adalah [Diffie-Hellman](../diffie-hellman/index.md) di atas kurva eliptik.

```mermaid
sequenceDiagram
    participant A as Alice
    participant B as Bob
    Note over A,B: Publik: kurva dan titik G
    A->>A: pilih a, hitung aG
    B->>B: pilih b, hitung bG
    A->>B: aG
    B->>A: bG
    A->>A: a(bG) = abG
    B->>B: b(aG) = abG
```

Koordinat $x$ dari $abG$ dilewatkan ke fungsi hash, lalu dipakai sebagai kunci [AES](../aes/index.md).

## Contoh kecil

Pada kurva mod 17, dengan $a = 3$ dan $b = 9$:

- Alice mengirim $3G = (10, 6)$.
- Bob mengirim $9G = (7, 6)$.
- Keduanya memperoleh $(13, 7)$.

## Yang perlu diingat

- **Periksa** bahwa titik yang diterima benar-benar ada di kurva. Titik palsu bisa membocorkan kunci privat.
- ECDH tidak membuktikan identitas, sehingga tetap rentan terhadap [man in the middle](../memecahkan-diffie-hellman/mitm.md) tanpa tanda tangan.

## Penjelasan

**Padanannya:**

| Diffie-Hellman | ECDH |
|---|---|
| $g$ | titik $G$ |
| $g^a \bmod p$ | $aG$ |
| $g^{ab}$ | $abG$ |

**Mengapa hasilnya sama?** Menjumlahkan $bG$ sebanyak $a$ kali sama dengan menjumlahkan $G$ sebanyak $a \times b$ kali, urutannya tidak berpengaruh.

Titik bersama tidak langsung dipakai sebagai kunci: ia di-hash dulu agar menjadi deretan byte yang merata.

Berikutnya: [ECDSA](ecdsa.md).
