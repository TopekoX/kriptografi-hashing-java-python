# Keamanan OTP

!!! tip "Bahasa sederhananya"
    OTP jauh lebih baik daripada kata sandi saja, tetapi masih bisa ditipu. Halaman ini menunjukkan caranya dan penangkalnya.

## Menebak kode

Kode 6 angka hanya punya 1.000.000 kemungkinan. Tanpa pembatasan, program bisa mencoba semuanya.

| Aturan server | Peluang penyerang |
|---|---|
| Tanpa batas | Cepat atau lambat berhasil |
| Maksimal 5 percobaan, 3 jendela diterima | Sekitar 15 dari 1.000.000 |

Karena itu **pembatasan percobaan** adalah bagian wajib, bukan tambahan.

## Memakai ulang kode

Kode yang baru saja dipakai masih berlaku sampai jendelanya habis. Orang yang mengintip dari belakang bisa mengetiknya lagi. Server yang baik **mencatat jendela terakhir** yang sudah diterima dan menolaknya kedua kali.

## Situs palsu

Ini kelemahan terbesar OTP.

```mermaid
sequenceDiagram
    participant A as Ani
    participant P as Situs palsu
    participant S as Situs asli
    A->>P: sandi + kode OTP
    P->>S: diteruskan saat itu juga
    S->>P: berhasil masuk
```

Kode 30 detik sudah cukup bagi program untuk meneruskannya. Penangkalnya:

- periksa alamat situs sebelum mengetik;
- **jangan pernah** menyebutkan kode OTP kepada siapa pun, termasuk yang mengaku petugas bank;
- pakai **passkey** atau kunci keamanan fisik bila tersedia. Keduanya terikat pada alamat situs, sehingga situs palsu tidak mendapat apa-apa.

## Menyimpan kunci di server

Berbeda dengan kata sandi, kunci OTP **tidak bisa** disimpan sebagai hash, karena server harus menghitung kode dari kunci aslinya. Jadi kunci itu harus dienkripsi, dan kunci enkripsinya disimpan terpisah dari basis data.

## Ringkasan

| Cara | Tahan pencurian sandi | Tahan situs palsu |
|---|---|---|
| Sandi saja | Tidak | Tidak |
| Sandi + SMS | Ya | Tidak |
| Sandi + TOTP | Ya | Tidak |
| Passkey / kunci fisik | Ya | Ya |

Selalu simpan **kode cadangan** yang diberikan saat pendaftaran. Jika ponsel hilang, itulah jalan masuk Anda.

Berikutnya: [Kuis](kuis.md).
