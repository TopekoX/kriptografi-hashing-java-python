# Konstruksi Spons

!!! tip "Bahasa sederhananya"
    Bayangkan spons: **celupkan** berkali-kali untuk menyerap pesan, lalu **peras** untuk mendapat hasil.

Spons **menyerap** air, lalu **diperas**. Keadaan dibagi dua:

| Bagian | SHA3-256 | Peran |
|---|---|---|
| **Rate** | 1088 bit (136 byte) | Tempat pesan masuk dan hasil keluar |
| **Kapasitas** | 512 bit | Tidak pernah disentuh langsung; sumber keamanan |

```mermaid
flowchart LR
    A["keadaan nol"] --> X1(("XOR blok 1"))
    X1 --> F1["permutasi f"]
    F1 --> X2(("XOR blok 2"))
    X2 --> F2["permutasi f"]
    F2 --> Z["peras: ambil bagian rate"]
```

## Versi mainan

Keadaan 8 bit, rate 4 bit (kiri), permutasi $f(s) = (5s + 3) \bmod 256$. Pesan: potongan `B` lalu `6`.

| Langkah | Hitungan | Keadaan |
|---|---|---|
| Awal | | `00` |
| Serap `B` | `00` XOR `B0` | `B0` |
| Permutasi | (5 × 176 + 3) mod 256 = 115 | `73` |
| Serap `6` | `73` XOR `60` | `13` |
| Permutasi | 5 × 19 + 3 = 98 | `62` |
| Peras | ambil 4 bit kiri | **`6`** |

Empat bit kanan (`2`) tidak pernah keluar. Karena sebagian keadaan tersembunyi, hash tidak bisa dilanjutkan.

## Penjelasan

**Dua bagian spons:** bagian luar (rate) bersentuhan dengan air; bagian inti (kapasitas) tidak pernah disentuh langsung.

**Membaca versi mainan:** keadaan 8 bit ditulis dua digit heksadesimal. "Serap `B`" berarti XOR dengan `B0`, karena hanya digit kiri yang boleh disentuh. Permutasi mengaduk keduanya.

Hasil akhir hanya digit kiri (`6`). Digit kanan tersembunyi, sehingga orang tidak bisa melanjutkan hitungan seperti pada SHA-256.

Berikutnya: [Permutasi Keccak](keccak.md).
