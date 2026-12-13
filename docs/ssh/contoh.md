# Contoh Perhitungan

!!! tip "Bahasa sederhananya"
    Kita peragakan "membuktikan punya kunci privat tanpa memperlihatkannya" dengan angka kecil.

Ani memakai kunci [RSA](../rsa/contoh.md) kecil:

| Kunci | Nilai | Disimpan di |
|---|---|---|
| Publik | $(e, n) = (17, 2773)$ | `authorized_keys` di server |
| Privat | $d = 157$ | Laptop Ani |

## Masuk

**1.** Sambungan ini punya nomor sesi **100**.

**2.** Laptop Ani menandatanganinya:

$$
s = 100^{157} \bmod 2773 = 1605
$$

**3.** Ani mengirim $s = 1605$. Angka 157 tidak pernah dikirim.

**4.** Server memeriksa dengan kunci publik:

$$
1605^{17} \bmod 2773 = 100
$$

Hasilnya sama dengan nomor sesi, sehingga pengirim pasti memegang pasangan kunci publik itu.

## Penyadap merekam 1605

Sambungan berikutnya bernomor **101**. Server mengharapkan angka yang jika dipangkatkan 17 menghasilkan 101, yaitu 2550. Rekaman 1605 menghasilkan 100, sehingga **ditolak**.

## Ringkasan

| Yang lewat jaringan | Yang tidak pernah lewat |
|---|---|
| Kunci publik, nomor sesi, tanda tangan | Kunci privat |

Pada SSH sungguhan angkanya jauh lebih besar, dan yang ditandatangani adalah [hash](../hashing/index.md) dari data sesi.

Berikutnya: [Praktik](praktik.md).
