# Menyimpan Kata Sandi

!!! tip "Bahasa sederhananya"
    Server tidak menyimpan kata sandi Anda, hanya **hasil olahannya**. Saat masuk, ketikan Anda diolah dengan cara yang sama lalu dicocokkan.

Aplikasi **tidak boleh** menyimpan kata sandi apa adanya. Jika basis data bocor, semua akun langsung terbuka.

## Tahap demi tahap

| Cara | Masalah |
|---|---|
| Teks polos | Langsung terbaca |
| SHA-256 polos | Sandi sama menghasilkan hash sama; sandi umum mudah ditebak |
| SHA-256 + salt | Tidak bisa dihitung di muka, tetapi masih terlalu cepat ditebak |
| **Salt + fungsi lambat** | Dianjurkan |

**Salt** adalah nilai acak yang berbeda untuk tiap pengguna dan disimpan bersama hash. Salt tidak rahasia.

**Fungsi lambat** seperti Argon2, scrypt, bcrypt, atau PBKDF2 sengaja membuat setiap tebakan mahal. Untuk satu kali masuk, jeda sepersekian detik tidak terasa; untuk miliaran tebakan, sangat terasa.

## Saat pengguna masuk

```mermaid
flowchart LR
    A["Sandi yang diketik"] --> C["PBKDF2"]
    B["Salt tersimpan"] --> C
    C --> D{"Sama dengan<br>hash tersimpan?"}
    D -->|ya| E["Diterima"]
    D -->|tidak| F["Ditolak"]
```

Server tidak pernah perlu "membuka" kata sandi.

## Penjelasan

**Cerita kebocoran:** basis data dicuri. Jika sandi disimpan polos, pencuri langsung membacanya dan mencobanya di surel Anda. Jika disimpan sebagai hash lambat bersalt, ia harus menebak satu per satu untuk tiap akun.

**Membaca diagram:** sandi yang diketik dan salt tersimpan masuk ke PBKDF2; hasilnya dibandingkan dengan yang tersimpan.

Itu sebabnya situs yang baik tidak bisa mengirimkan kata sandi lama Anda, hanya bisa membuat yang baru.

Berikutnya: [Memeriksa Keutuhan Berkas](berkas.md).
