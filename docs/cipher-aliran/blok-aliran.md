# Cipher Blok dan Cipher Aliran

!!! tip "Bahasa sederhananya"
    Cipher blok mengunci data per **kotak**, cipher aliran mengunci per **tetes**.

```mermaid
flowchart LR
    K["Kunci + nonce"] --> G["Pembangkit"]
    G --> A["Aliran kunci"]
    P["Plaintext"] --> X(("XOR"))
    A --> X
    X --> C["Ciphertext"]
```

| Hal | Cipher blok | Cipher aliran |
|---|---|---|
| Satuan | Blok tetap (AES: 16 byte) | Byte atau bit |
| Padding | Perlu pada mode tertentu | Tidak |
| Contoh | DES, AES | ChaCha20, RC4 |

Enkripsi dan dekripsinya operasi yang sama. Panjang ciphertext sama dengan panjang pesan.

## Satu aturan keras

Pasangan **kunci dan nonce tidak boleh dipakai dua kali**. Jika terulang:

$$
c_1 \oplus c_2 = p_1 \oplus p_2
$$

Itulah salah satu sebab [WEP](../penerapan/wifi.md) runtuh. **RC4** sendiri kini dianggap rusak dan sudah dihapus dari TLS.

## Penjelasan

**Membaca diagram** dari kiri: kunci dan nonce masuk ke "pembangkit", keluarlah aliran kunci. Aliran itu dicampur (XOR) dengan plaintext, hasilnya ciphertext.

**Contoh satu byte:**

```text
plaintext     01001011   (huruf K)
aliran kunci  00010011
XOR           01011000   ciphertext
XOR lagi      01001011   kembali K
```

**Nonce** adalah nomor sekali pakai. Gunanya agar kunci yang sama menghasilkan aliran berbeda untuk tiap pesan.

Berikutnya: [LFSR](lfsr.md).
