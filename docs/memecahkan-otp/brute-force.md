# Mengapa Brute Force Tidak Berguna?

## Ruang kunci

| Cipher | Jumlah kunci (alfabet 26 huruf) |
|---|---|
| Caesar | $26$ |
| Vigenère | $26^{\text{panjang kunci}}$ |
| One-Time Pad | $26^{\text{panjang pesan}}$ |

Untuk pesan 100 huruf, ruang kunci OTP adalah $26^{100}$, jauh melampaui kemampuan komputer mana pun.

## Tetapi bukan itu alasan utamanya

Andaikan kita **mampu** mencoba semua kunci. Tetap tidak ada gunanya.

Pada [brute force Caesar](../memecahkan-caesar/brute-force.md), hanya satu hasil yang bermakna, sehingga kuncinya ketahuan. Pada OTP, hasil percobaan berisi **semua** pesan yang panjangnya sama:

```text
Ciphertext lima huruf dapat "dibuka" menjadi:
ABADI, ADIKU, AKRAB, ALAMI, ... dan setiap kata lima huruf lainnya
```

Semuanya valid. Tidak ada petunjuk mana yang benar-benar dikirim.

```mermaid
flowchart LR
    C[Satu ciphertext] --> K1[Kunci 1] --> P1[Pesan A]
    C --> K2[Kunci 2] --> P2[Pesan B]
    C --> K3[Kunci 3] --> P3[Pesan C]
```

Berikutnya: [Kerahasiaan Sempurna Shannon](shannon.md).
