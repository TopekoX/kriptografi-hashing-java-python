# Menyimpan dan Memilih

!!! tip "Bahasa sederhananya"
    Cara menyimpan hasil di basis data, dan memilih KDF sesuai keadaan.

## Format simpanan

Simpan semua parameter bersama hash, misalnya:

```text
pbkdf2_sha256$600000$<salt base64>$<hash base64>
```

Argon2 memiliki format baku serupa:

```text
$argon2id$v=19$m=65536,t=3,p=4$<salt>$<hash>
```

## Alur masuk

```mermaid
flowchart TD
    A["Pengguna memasukkan sandi"] --> B["Ambil salt dan parameter"]
    B --> C["Turunkan ulang"]
    C --> D{"Sama? (waktu tetap)"}
    D -->|tidak| E["Tolak"]
    D -->|ya| F["Terima"]
    F --> G["Parameter lama? Simpan ulang dengan yang baru"]
```

## Memilih KDF

| Keadaan | Pilihan |
|---|---|
| Aplikasi baru, pustaka tersedia | **Argon2id** |
| Hanya pustaka standar Python | scrypt |
| Hanya JDK, atau wajib standar FIPS | PBKDF2-HMAC-SHA256 |
| Rahasia sudah acak dan kuat | HKDF |

## Pelindung tambahan

- **Pepper**: rahasia yang sama untuk semua akun, disimpan **terpisah** dari basis data.
- Batasi percobaan masuk.
- Sediakan autentikasi dua faktor.
- Izinkan kata sandi panjang dan pengelola kata sandi.

## Penjelasan

**Membedah contoh simpanan** `pbkdf2_sha256$600000$<salt>$<hash>`, dipisah tanda `$`:

| Bagian | Gunanya |
|---|---|
| `pbkdf2_sha256` | Cara apa yang dipakai |
| `600000` | Berapa putaran |
| salt | Bumbu milik pengguna ini |
| hash | Hasil untuk dicocokkan |

**Pepper** mirip salt, tetapi sama untuk semua dan dirahasiakan di luar basis data. Jika hanya basis data yang dicuri, pencuri masih kekurangan satu bahan.

Berikutnya: [HKDF](hkdf.md).
