# HKDF

!!! tip "Bahasa sederhananya"
    HKDF membuat **beberapa kunci berbeda** dari satu rahasia yang sudah kuat.

**HKDF** (RFC 5869) bekerja dalam dua tahap.

| Tahap | Rumus | Guna |
|---|---|---|
| Ekstrak | $PRK = HMAC(salt, rahasia)$ | Meratakan bahan menjadi kunci seragam |
| Kembangkan | $T_i = HMAC(PRK, T_{i-1} \| info \| i)$ | Menghasilkan sepanjang yang diperlukan |

## Guna `info`

`info` adalah label kegunaan. Dari satu rahasia bisa dibuat kunci yang saling bebas:

```mermaid
flowchart TB
    R["rahasia bersama"] --> P["PRK"]
    P -->|"info = enkripsi"| K1["kunci enkripsi"]
    P -->|"info = mac"| K2["kunci MAC"]
    P -->|"info = iv"| K3["IV"]
```

Jika satu kunci bocor, yang lain tidak bisa dihitung darinya. [TLS 1.3](../penerapan/tls.md) menurunkan semua kuncinya dengan HKDF.

## Penjelasan

**Analogi:** satu adonan induk dicetak menjadi beberapa kue. Labelnya (`info`) menentukan cetakan mana yang dipakai.

**Dua tahapnya:**

1. **Ekstrak:** bahan yang tidak rata diolah menjadi satu kunci induk yang rapi.
2. **Kembangkan:** dari kunci induk dibuat sebanyak yang diperlukan.

Mengapa tidak memakai satu kunci untuk semua? Agar kebocoran di satu bagian tidak menjalar ke bagian lain.

Berikutnya: [Kuis](kuis.md).
