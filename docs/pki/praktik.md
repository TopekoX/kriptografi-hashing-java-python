# Praktik dengan OpenSSL

!!! tip "Bahasa sederhananya"
    Kita menjadi CA sendiri di komputer untuk memahami prosesnya. Sertifikatnya hanya dipercaya oleh Anda.

Membuat CA sendiri untuk **latihan dan pengembangan lokal**. Perintah berikut memakai OpenSSL 3.

!!! warning
    Jalankan di folder kosong. Berkas `.key` adalah kunci privat: jangan dibagikan atau di-commit.

## 1. Membuat CA akar

```bash
openssl req -x509 -newkey rsa:2048 -nodes -keyout ca.key -out ca.crt \
  -days 365 -subj "/CN=CA Contoh"
```

## 2. Server membuat permintaan (CSR)

```bash
openssl req -newkey rsa:2048 -nodes -keyout server.key -out server.csr \
  -subj "/CN=localhost" -addext "subjectAltName=DNS:localhost"
```

## 3. CA menandatangani

```bash
openssl x509 -req -in server.csr -CA ca.crt -CAkey ca.key -CAcreateserial \
  -days 90 -copy_extensions copy -out server.crt
```

`-copy_extensions copy` menyalin isi permintaan apa adanya. CA sungguhan wajib memeriksanya lebih dulu.

## 4. Memeriksa

```bash
openssl verify -CAfile ca.crt server.crt   # server.crt: OK
openssl verify server.crt                  # gagal: CA tidak dikenal
openssl x509 -in server.crt -noout -subject -issuer -ext subjectAltName
```

Java bisa membaca sertifikat yang sama:

```bash
keytool -printcert -file server.crt
```

Jangan menambahkan CA latihan ke daftar kepercayaan sistem yang dipakai sehari-hari.

## Penjelasan

**Berkas yang akan muncul:**

| Berkas | Isinya | Boleh dibagikan? |
|---|---|---|
| `ca.key` | Kunci privat CA | Tidak |
| `ca.crt` | Sertifikat CA | Ya |
| `server.key` | Kunci privat server | Tidak |
| `server.csr` | Formulir permintaan | Ya |
| `server.crt` | Sertifikat server | Ya |

**Arti beberapa opsi:** `-x509` membuat sertifikat langsung, `-nodes` tidak mengunci berkas kunci dengan kata sandi (hanya untuk latihan), `-subj` mengisi nama, `-days` masa berlaku.

Berikutnya: [Kuis](kuis.md).
