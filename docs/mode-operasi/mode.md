# CBC, CFB, OFB, dan CTR

!!! tip "Bahasa sederhananya"
    Halaman ini merangkum lima mode dalam satu tabel rumus. Tidak perlu dihafal; pahami **apa yang dicampur dengan apa**.

Di bawah ini $E$ adalah enkripsi AES, $p_i$ blok plaintext, dan $c_i$ blok ciphertext.

| Mode | Rumus enkripsi | Padding | Enkripsi paralel |
|---|---|---|---|
| ECB | $c_i = E(p_i)$ | Ya | Ya |
| CBC | $c_i = E(p_i \oplus c_{i-1})$, $c_0 = IV$ | Ya | Tidak |
| CFB | $c_i = p_i \oplus E(c_{i-1})$, $c_0 = IV$ | Tidak | Tidak |
| OFB | $c_i = p_i \oplus o_i$, $o_i = E(o_{i-1})$, $o_0 = IV$ | Tidak | Tidak (aliran bisa disiapkan dulu) |
| CTR | $c_i = p_i \oplus E(\text{awal} + i - 1)$ | Tidak | Ya |

CFB, OFB, dan CTR mengubah cipher blok menjadi [cipher aliran](../cipher-aliran/index.md). Ketiganya hanya memakai **fungsi enkripsi**, bahkan untuk dekripsi.

## IV dan nonce

| Mode | Syarat IV atau nonce |
|---|---|
| CBC, CFB | Acak dan tidak bisa ditebak |
| OFB, CTR | Tidak boleh pernah terulang dengan kunci yang sama |

IV tidak rahasia dan dikirim bersama ciphertext. Mengulangnya pada CTR atau OFB sama berbahayanya dengan [memakai ulang One-Time Pad](../memecahkan-otp/kelemahan.md).

Rincian CBC dan padding ada di [bab DES](../des/mode-padding.md). Untuk pemakaian nyata, pilih [GCM](../autentikasi-pesan/aead.md), yaitu CTR ditambah pemeriksaan keutuhan.

## Penjelasan

**Cara membaca lambang:**

| Lambang | Dibaca |
|---|---|
| $p_i$ | Blok pesan ke-$i$ |
| $c_i$ | Blok hasil ke-$i$ |
| $c_{i-1}$ | Blok hasil sebelumnya |
| $E(\dots)$ | "Dikunci dengan AES" |
| $\oplus$ | XOR |

Contoh baris CBC: $c_i = E(p_i \oplus c_{i-1})$ berarti "campur blok pesan dengan hasil sebelumnya, lalu kunci dengan AES".

**Paralel** artinya beberapa blok bisa dikerjakan bersamaan, sehingga lebih cepat di prosesor banyak inti.

Berikutnya: [Contoh Perhitungan](contoh.md).
