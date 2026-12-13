# Algoritma

!!! tip "Bahasa sederhananya"
    Versi angka dari campuran warna: "mencampur" berarti memangkatkan lalu mengambil sisa bagi.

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

## Penjelasan

**Membaca diagram** dari atas ke bawah:

1. Semua orang tahu $p$ dan $g$.
2. Alice dan Bob masing-masing memilih angka rahasia.
3. Masing-masing mengirim $g$ pangkat rahasianya.
4. Masing-masing memangkatkan kiriman lawan dengan rahasia sendiri.

**Mengapa hasilnya sama?** Urutan pangkat tidak berpengaruh: $(g^b)^a$ dan $(g^a)^b$ sama-sama $g$ pangkat $a \times b$.

Hati-hati dengan huruf besar dan kecil: $a$ rahasia Alice, sedangkan $A$ adalah yang ia kirim.

Berikutnya: [Contoh Perhitungan](contoh.md).
