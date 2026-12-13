# Mengapa Brute Force Tidak Berguna?

!!! tip "Bahasa sederhananya"
    Biasanya penyerang tahu ia berhasil saat hasil bukaannya terbaca. Pada OTP, **semua** pesan yang masuk akal bisa muncul, sehingga ia tidak pernah tahu mana yang benar.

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

## Penjelasan

**Analogi:** Anda menemukan kertas berisi "_ _ _ _ _". Anda bisa mengisinya dengan `MAKAN`, `TIDUR`, atau `PERGI`. Semuanya pas lima huruf, dan kertas itu tidak memberi tahu apa pun selain panjangnya.

Ciphertext OTP berada pada keadaan yang sama. Yang bocor hanya **panjang** pesan.

Bandingkan dengan Caesar: dari 26 percobaan, biasanya hanya satu yang berbentuk kata. Di situlah penyerang menang. OTP menutup celah itu.

Berikutnya: [Kerahasiaan Sempurna Shannon](shannon.md).
