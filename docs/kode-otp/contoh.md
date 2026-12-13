# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    Kita telusuri satu kode dari awal sampai akhir, memakai kunci uji resmi yang juga dipakai untuk menguji aplikasi autentikator.

Kunci uji dari dokumen standar (RFC 4226 dan 6238) adalah teks `12345678901234567890`. Jangan memakainya untuk akun sungguhan.

## Langkah demi langkah pada detik ke-59

**1. Nomor jendela**

$$
T = \lfloor 59 / 30 \rfloor = 1
$$

**2. HMAC-SHA1** dari angka 1 (ditulis 8 byte) menghasilkan 20 byte:

```text
75a48a19d4cbe100644e8ac1397eea747a2d33ab
```

**3. Posisi potong.** Byte terakhir `ab`. Ambil digit kanannya: `b`, yaitu **11**.

**4. Ambil 4 byte** mulai posisi 11 (dihitung dari 0):

| Posisi | 0 | 1 | … | 11 | 12 | 13 | 14 |
|---|---|---|---|---|---|---|---|
| Byte | 75 | a4 | … | **c1** | **39** | **7e** | **ea** |

**5. Hapus bit paling depan.** `c1397eea` menjadi `41397eea`, yaitu bilangan **1094287082**.

**6. Ambil 6 angka terakhir:**

$$
1094287082 \bmod 1000000 = 287082
$$

Kode yang tampil di ponsel: **287082**.

## Jendela berikutnya

Pada detik ke-60, $T = 2$. HMAC-nya sama sekali berbeda, dan kodenya menjadi **359152**. Dari 287082 tidak ada cara menebak 359152 tanpa kunci.

## Memeriksa dengan toleransi

Kode 287082 (jendela 1) diperiksa pada dua waktu:

| Diperiksa pada detik | Jendela server | Yang dicoba | Hasil |
|---|---|---|---|
| 75 | 2 | 1, 2, 3 | Diterima |
| 125 | 4 | 3, 4, 5 | Ditolak |

## Coba sendiri

Jendela berapa pada detik ke-1111111109? Bagi dengan 30 dan buang sisanya. Jawabannya **37037036**.

Berikutnya: [Keamanan OTP](keamanan.md).
