# Kuis

??? question "1. Sebutkan tiga bagian JWT."
    Kepala, isi, dan cap.

??? question "2. Apakah isi JWT dirahasiakan?"
    Tidak. Base64URL bisa dibaca siapa saja.

??? question "3. Apa gunanya klaim exp?"
    Membatasi masa berlaku token.

??? question "4. Mengapa server tidak boleh menuruti algoritma dari token?"
    Penyerang bisa memilih `none`.

??? question "5. Mengapa kunci HS256 harus panjang dan acak?"
    Agar tidak bisa ditebak dari sebuah token.

??? question "6. Apa kesulitan token bertanda dibanding sesi di server?"
    Sulit dibatalkan sebelum kedaluwarsa.

Berikutnya: [Implementasi Python](implementasi-python.md).
