# Seberapa Aman RSA?

!!! tip "Bahasa sederhananya"
    Seberapa besar angka yang sudah berhasil dibongkar orang, dan berapa yang aman dipakai.

RSA **bisa** dipecahkan secara teori, karena faktor $n$ pasti ada. Yang tidak tersedia adalah cara mencarinya dalam waktu yang masuk akal.

| Ukuran modulus | Keadaan |
|---|---|
| 512 bit | Sudah bisa dipecahkan dengan biaya murah |
| 829 bit (RSA-250) | Berhasil difaktorkan pada 2020 dengan komputasi sangat besar |
| 1024 bit | Jangan dipakai lagi |
| 2048 bit | Minimum saat ini |
| 3072 bit ke atas | Dianjurkan untuk data jangka panjang |

Algoritma terbaik saat ini, **General Number Field Sieve**, jauh lebih cepat daripada Pollard rho untuk bilangan besar, tetapi tetap tidak sanggup menghadapi 2048 bit.

## Komputer kuantum

**Algoritma Shor** dapat memfaktorkan bilangan dengan cepat pada komputer kuantum yang cukup besar. Mesin sebesar itu belum ada. Meski begitu, data yang disadap sekarang bisa disimpan untuk dibuka kelak, sehingga kriptografi **pasca-kuantum** mulai diterapkan.

## Penjelasan

**Membaca tabel:** angka bit adalah panjang $n$. RSA-250 memiliki 250 digit desimal, dan butuh ribuan tahun-inti komputer untuk difaktorkan. RSA 2048 bit sekitar 617 digit, jauh lebih berat lagi.

**Mengapa tidak linear?** Menambah panjang kunci tidak sekadar menambah sedikit pekerjaan penyerang, tetapi melipatgandakannya berkali-kali.

**Saran untuk pemula:** gunakan minimal 2048 bit, pilih 3072 bit untuk data yang harus aman bertahun-tahun, dan ikuti anjuran lembaga standar karena batas ini berubah seiring waktu.

Berikutnya: [Kuis](kuis.md).
