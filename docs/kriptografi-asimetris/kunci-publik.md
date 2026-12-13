# Kunci Publik dan Privat

!!! tip "Bahasa sederhananya"
    Setiap orang punya **dua kunci**: satu boleh disebar ke siapa saja, satu disimpan sendiri. Yang dikunci dengan yang satu hanya bisa dibuka dengan yang lain.

Setiap orang memiliki dua kunci yang **berpasangan**:

| Kunci | Siapa yang boleh tahu | Untuk kerahasiaan | Untuk tanda tangan |
|---|---|---|---|
| Publik | Semua orang | Mengenkripsi | Memeriksa tanda tangan |
| Privat | Hanya pemiliknya | Mendekripsi | Membuat tanda tangan |

## Mengirim pesan rahasia

Alice memakai kunci publik **Bob**. Hanya kunci privat Bob yang bisa membukanya.

```mermaid
sequenceDiagram
    participant A as Alice
    participant B as Bob
    B->>A: kunci publik Bob (boleh terbuka)
    A->>A: enkripsi dengan kunci publik Bob
    A->>B: ciphertext
    B->>B: dekripsi dengan kunci privat Bob
```

Kunci privat **tidak pernah dikirim**.

!!! warning "Pastikan kunci publiknya asli"
    Jika penyerang mengganti kunci publik Bob dengan miliknya, Alice mengenkripsi untuk penyerang. Karena itu dipakai **sertifikat**, seperti pada HTTPS.

## Bukan pengganti cipher simetris

Operasi asimetris jauh lebih lambat. Dalam praktik keduanya digabung (*hybrid*): kriptografi asimetris menyepakati atau mengirim kunci, lalu AES mengenkripsi datanya.

## Penjelasan

**Analogi kotak surat.** Kotak surat di depan rumah Bob punya lubang: siapa pun bisa **memasukkan** surat (kunci publik). Hanya Bob yang punya anak kunci untuk **mengambilnya** (kunci privat).

**Membaca tabel:** arah pemakaian bergantung pada tujuan.

| Tujuan | Yang dipakai lebih dulu |
|---|---|
| Mengirim rahasia ke Bob | Kunci **publik** Bob |
| Membuktikan "ini dari saya" | Kunci **privat** sendiri |

Alice dan Bob tidak perlu bertemu untuk berbagi rahasia, karena yang dikirim lewat jalan umum hanya kunci publik.

Berikutnya: [Fungsi Pintu Rahasia](pintu-rahasia.md).
