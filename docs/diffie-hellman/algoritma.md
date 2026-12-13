# Algoritma

**Parameter umum** (boleh diketahui siapa saja): prima besar $p$ dan pembangkit $g$.

```mermaid
sequenceDiagram
    participant A as Alice
    participant B as Bob
    Note over A,B: p dan g diketahui umum
    A->>A: pilih rahasia a
    B->>B: pilih rahasia b
    A->>B: A = g^a mod p
    B->>A: B = g^b mod p
    A->>A: K = B^a mod p
    B->>B: K = A^b mod p
```

## Mengapa hasilnya sama?

$$
B^a \equiv (g^b)^a = g^{ab} = (g^a)^b \equiv A^b \pmod p
$$

## Siapa tahu apa?

| Nilai | Alice | Bob | Penyadap |
|---|:-:|:-:|:-:|
| $p$, $g$, $A$, $B$ | ya | ya | ya |
| $a$ | ya | tidak | tidak |
| $b$ | tidak | ya | tidak |
| $K$ | ya | ya | tidak |

Untuk mendapat $K$, cara yang diketahui adalah mencari $a$ atau $b$ dari $A$ atau $B$, yaitu memecahkan logaritma diskret.

!!! tip "Istilah"
    $a$ dan $b$ adalah **kunci privat**, $A$ dan $B$ **kunci publik**, $K$ **rahasia bersama**.

Berikutnya: [Contoh Perhitungan](contoh.md).
