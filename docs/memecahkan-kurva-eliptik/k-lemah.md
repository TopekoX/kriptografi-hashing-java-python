# Nilai k yang Bisa Ditebak

!!! tip "Bahasa sederhananya"
    $k$ tidak harus kembar untuk berbahaya. Asal **bisa ditebak**, kunci privat ikut bocor.

$k$ tidak perlu terulang untuk berbahaya. Cukup **bisa ditebak**, misalnya berasal dari jam, penghitung, atau [pembangkit acak semu](../one-time-pad/bilangan-acak.md) yang lemah.

Dengan **satu** tanda tangan saja, penyerang mencoba tiap kandidat $k$ sampai $x(kG) \bmod n$ sama dengan $r$, lalu menghitung:

$$
d = \frac{sk - z}{r} \bmod n
$$

Yang menentukan keamanan di sini bukan ukuran kurva, melainkan **banyaknya kemungkinan $k$**. Kurva 256 bit dengan $k$ dari 100.000 kemungkinan hanya sekuat 100.000 tebakan.

!!! example "Kejadian nyata"
    Pada 2013, cacat pada pembangkit angka acak di Android membuat sejumlah dompet Bitcoin mengulang nilai $k$, dan dana penggunanya dicuri.

## Penjelasan

**Analogi:** Anda memakai gembok sangat kuat, tetapi menaruh anak kuncinya di salah satu dari 100 pot bunga. Pencuri tidak membobol gembok; ia memeriksa pot.

**Cara penyerang memeriksa tebakan:** hitung $kG$ untuk tiap kandidat, lalu cocokkan koordinat x-nya dengan $r$. Kalau cocok, tebakannya benar, dan $d$ tinggal dihitung.

Sumber $k$ yang lemah: waktu saat ini, nomor urut, atau `Random` biasa. Semuanya punya kemungkinan yang sempit.

Berikutnya: [Praktik Aman](praktik.md).
