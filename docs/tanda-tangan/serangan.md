# Serangan dan Kesalahan

## Menyerang hash

Penyerang menyiapkan dua dokumen berbeda dengan hash sama, meminta yang tampak wajar ditandatangani, lalu memindahkan tanda tangannya ke dokumen lain. Ini sudah nyata pada **MD5** dan **SHA-1**, sehingga keduanya tidak boleh dipakai untuk tanda tangan.

## Verifikasi yang ceroboh

Skema lama **PKCS#1 v1.5** masih banyak dipakai. Pada 2006, Bleichenbacher menunjukkan bahwa pustaka yang tidak memeriksa seluruh padding bisa menerima tanda tangan palsu untuk kunci dengan $e = 3$.

## Acak yang buruk

Pada [ECDSA](../kurva-eliptik/ecdsa.md) dan DSA, nilai $k$ yang terulang [membocorkan kunci privat](../memecahkan-kurva-eliptik/k-terulang.md).

## Kunci publik palsu

Jika penyerang berhasil membuat Anda percaya bahwa kuncinya milik orang lain, semua tanda tangannya lolos. Obatnya [sertifikat](../pki/index.md).

## Daftar periksa

- [x] Pakai pustaka standar, bukan tulisan sendiri.
- [x] Hash SHA-256 atau lebih kuat.
- [x] RSA minimal 2048 bit dengan PSS, atau Ed25519.
- [x] Sertakan konteks (tujuan, waktu) di dalam yang ditandatangani.
- [x] Lindungi kunci privat.

Berikutnya: [Kuis](kuis.md).
