# Cara Kerja CBC dan CTR

!!! tip "Bahasa sederhananya"
    Dua mode terpenting: **CBC** menyambung blok seperti rantai, sedangkan **CTR** membuat "tinta penyamar" dari angka urut.

## CBC: blok saling merantai

```mermaid
flowchart LR
    IV["IV"] --> X1(("XOR"))
    P1["p1"] --> X1
    X1 --> E1["AES"] --> C1["c1"]
    C1 --> X2(("XOR"))
    P2["p2"] --> X2
    X2 --> E2["AES"] --> C2["c2"]
```

Dekripsi membalik urutannya: $p_i = D(c_i) \oplus c_{i-1}$.

| Akibat rantai | Penjelasan |
|---|---|
| Enkripsi harus berurutan | $c_2$ butuh $c_1$ |
| Dekripsi bisa paralel | Semua $c_i$ sudah tersedia |
| Kesalahan 1 bit pada $c_1$ | $p_1$ rusak seluruhnya, $p_2$ berubah 1 bit |

## CTR: mengenkripsi penghitung

```mermaid
flowchart LR
    N["penghitung 1"] --> E1["AES"] --> X1(("XOR"))
    P1["p1"] --> X1 --> C1["c1"]
    M["penghitung 2"] --> E2["AES"] --> X2(("XOR"))
    P2["p2"] --> X2 --> C2["c2"]
```

AES tidak pernah menyentuh pesan; ia hanya menghasilkan **aliran kunci**. Karena itu:

- tiap blok bisa dikerjakan terpisah dan paralel;
- blok ke-1000 bisa dibuka tanpa membuka 999 blok sebelumnya;
- tidak perlu padding;
- kesalahan 1 bit ciphertext hanya mengubah 1 bit plaintext.

## Memilih mode

| Kebutuhan | Pilihan |
|---|---|
| Aplikasi baru | **GCM** (CTR ditambah tag) |
| Sistem lama | CBC, **ditambah** MAC |
| Tidak pernah | ECB |

## Penjelasan

**Membaca diagram CBC** dari kiri: `p1` dicampur `IV`, dikunci AES, keluar `c1`. Lalu `c1` dipakai mencampur `p2`. Begitu seterusnya. Tanda **XOR** dalam lingkaran berarti "campurkan bit demi bit".

**Membaca diagram CTR:** yang masuk ke AES bukan pesan, melainkan **nomor urut** 1, 2, 3. Hasil AES lalu dicampur dengan pesan.

**Ibaratnya:**

- CBC: tiap halaman buku dikunci memakai halaman sebelumnya. Harus berurutan.
- CTR: tiap halaman punya gembok bernomor sendiri. Bisa dibuka acak.

Berikutnya: [CBC, CFB, OFB, CTR](mode.md).
