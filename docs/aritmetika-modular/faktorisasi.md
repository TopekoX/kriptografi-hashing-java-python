# Faktorisasi

!!! tip "Bahasa sederhananya"
    Faktorisasi adalah mencari bilangan prima apa saja yang jika dikalikan menghasilkan suatu angka.

**Faktorisasi prima** adalah menguraikan bilangan menjadi perkalian bilangan prima:

$$
210 = 2 \times 3 \times 5 \times 7
$$

**Teorema dasar aritmetika:** setiap bilangan bulat lebih dari 1 punya tepat satu susunan faktor prima (urutan diabaikan).

## Fungsi pintu rahasia

Mengalikan sangat cepat; mencari faktor bilangan besar sangat lambat. Keamanan **RSA**, yang banyak dipakai pada sertifikat situs web, bertumpu pada hal ini.

Algoritma yang jauh lebih baik daripada coba bagi memang ada, tetapi belum ada yang cukup cepat untuk bilangan 2048 bit. Jika suatu saat ditemukan, RSA tidak lagi aman.

## Penjelasan

**Rasakan sendiri perbedaannya:**

- Hitung $61 \times 53$. Mudah: 3.233.
- Sekarang cari dua bilangan yang hasil kalinya 3.599, tanpa petunjuk. Anda harus mencoba satu per satu (jawabannya $59 \times 61$).

Makin besar angkanya, makin jauh selisih kesulitan dua arah itu. Untuk angka ratusan digit, perkalian selesai sekejap, sedangkan pencarian faktor tidak selesai dalam waktu yang masuk akal.

Inilah yang disebut **pintu rahasia**: mudah ke satu arah, sulit kembali kecuali punya petunjuk.

Berikutnya: [Logaritma Diskret](logaritma-diskret.md).
