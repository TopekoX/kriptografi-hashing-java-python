# Struktur Feistel

Blok 64 bit dibelah menjadi paruh kiri $L$ dan paruh kanan $R$, masing-masing 32 bit. Setiap ronde menghitung:

$$
L_i = R_{i-1} \qquad R_i = L_{i-1} \oplus f(R_{i-1}, K_i)
$$

Paruh kanan pindah utuh ke kiri. Paruh kanan yang baru adalah paruh kiri lama yang di-XOR dengan hasil **fungsi ronde** $f$.

```mermaid
flowchart TD
    A[Blok plaintext 64 bit] --> B[Permutasi awal IP]
    B --> C[L0 32 bit dan R0 32 bit]
    C --> D[16 ronde dengan K1 sampai K16]
    D --> E[Tukar kedua paruh]
    E --> F[Permutasi akhir, kebalikan IP]
    F --> G[Blok ciphertext 64 bit]
```

Satu ronde:

```mermaid
flowchart TD
    L[L lama] --> X((XOR))
    R[R lama] --> F[fungsi f]
    K[Subkunci] --> F
    F --> X
    R --> LB[L baru]
    X --> RB[R baru]
```

Keuntungan struktur ini: fungsi $f$ **tidak perlu bisa dibalik**, dan dekripsi memakai rangkaian yang sama.

Berikutnya: [Permutasi dan Subkunci](subkunci.md).
