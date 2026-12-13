# Seberapa Aman RSA?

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

Berikutnya: [Kuis](kuis.md).
