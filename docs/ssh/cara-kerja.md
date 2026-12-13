# Cara Kerja

!!! tip "Bahasa sederhananya"
    Pertama dibuat lorong terkunci, lalu server menunjukkan identitasnya, baru Anda menunjukkan identitas Anda di dalam lorong itu.

## Urutan sambungan

```mermaid
sequenceDiagram
    participant A as Laptop Ani
    participant S as Server
    A->>S: daftar algoritma + kunci sementara
    S->>A: kunci sementara + kunci server + tanda tangan
    A->>A: cocokkan sidik jari server
    Note over A,S: mulai terenkripsi
    A->>S: kunci publik Ani
    A->>S: tanda tangan atas nomor sesi
    S->>A: diterima
```

### 1. Menyepakati kunci

Sama seperti [TLS](../penerapan/tls.md): keduanya memakai [ECDH](../kurva-eliptik/ecdh.md) dengan kunci sementara. Hasilnya rahasia bersama yang juga menentukan **nomor sesi**, angka unik untuk sambungan itu.

### 2. Server membuktikan diri

Server punya kunci tetap, disebut **host key**. Ia menandatangani data jabat tangan dengan kunci privatnya.

Berbeda dengan web, SSH biasanya **tidak memakai CA**. Sebagai gantinya dipakai cara *percaya pada pertemuan pertama*:

| Keadaan | Yang terjadi |
|---|---|
| Server belum pernah dikunjungi | Anda diminta mencocokkan sidik jari, lalu dicatat di `known_hosts` |
| Sidik jari sama dengan catatan | Diteruskan tanpa bertanya |
| Sidik jari **berbeda** | Peringatan keras, sambungan ditolak |

### 3. Anda membuktikan diri

Server menyimpan daftar kunci publik yang boleh masuk, di berkas `authorized_keys`. Klien menandatangani data yang memuat nomor sesi.

Mengapa memuat nomor sesi? Agar tanda tangan itu tidak bisa direkam lalu dipakai lagi: sambungan berikutnya punya nomor lain.

## Berkas yang terlibat

| Berkas | Letak | Isi |
|---|---|---|
| `id_ed25519` | Komputer Anda | Kunci privat |
| `id_ed25519.pub` | Komputer Anda | Kunci publik |
| `known_hosts` | Komputer Anda | Sidik jari server yang dikenal |
| `authorized_keys` | Server | Kunci publik yang boleh masuk |

Semuanya ada di folder `~/.ssh`.

Berikutnya: [Contoh Perhitungan](contoh.md).
