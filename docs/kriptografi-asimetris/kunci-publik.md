# Kunci Publik dan Privat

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

Berikutnya: [Fungsi Pintu Rahasia](pintu-rahasia.md).
