# Pendekatan Machine Learning

Pendekatan lain adalah melatih **model** agar mengenali bahasa dari contoh. Halaman ini hanya gambaran konsep.

## Alur umum

```mermaid
flowchart LR
    A[Kumpulan kalimat berlabel] --> B[Bagi: latih 80% dan uji 20%]
    B --> C[Ubah teks menjadi angka]
    C --> D[Latih model]
    D --> E[Uji dan evaluasi]
```

1. **Data latih**: banyak kalimat yang sudah diberi label bahasanya.
2. **Pembagian data**: sebagian untuk melatih, sisanya untuk menguji dengan kalimat yang belum pernah dilihat model.
3. **Vektorisasi**: model hanya mengerti angka. Salah satu caranya **TF-IDF** (*Term Frequency–Inverse Document Frequency*), yang memberi bobot tinggi pada kata yang sering muncul di satu kalimat tetapi jarang di kalimat lain.
4. **Pelatihan**: misalnya dengan *logistic regression*, *k-nearest neighbors*, *support vector machine*, atau jaringan saraf.
5. **Evaluasi**: diukur dengan **akurasi** dan ***confusion matrix*** (tabel yang menunjukkan bahasa mana tertukar dengan bahasa mana).

Di Python, pustaka **scikit-learn** menyediakan semua langkah tersebut.

## Kamus atau machine learning?

Untuk membantu memecahkan sandi klasik, kamus sudah memadai: mudah dipahami, tanpa data latih, dan hasilnya bisa ditelusuri. Machine learning layak dipakai jika harus membedakan banyak bahasa atau teks yang penulisannya sangat beragam.

## Ringkasan bab

- Deteksi bahasa membuat serangan brute force bisa berjalan otomatis.
- Pendekatan kamus: pecah kata, hitung yang dikenal, bandingkan dengan ambang.
- Pakai `set`/`HashSet` agar pencarian cepat.
