# Kuis

??? question "1. Nilai apa yang harus dicari penyadap pasif?"
    Salah satu kunci privat, $a$ atau $b$.

??? question "2. Apakah man in the middle memecahkan logaritma diskret?"
    Tidak. Ia memanfaatkan tidak adanya autentikasi.

??? question "3. Berapa rahasia bersama yang terbentuk saat Mallory menyusup?"
    Dua: satu dengan Alice, satu dengan Bob.

??? question "4. Mengapa menambahkan SHA-256 tidak membantu?"
    Mallory bisa menghitung hash untuk nilai palsunya sendiri.

??? question "5. Sebutkan cara yang benar untuk mencegahnya."
    Tanda tangan digital dengan sertifikat, atau HMAC bila sudah ada kunci bersama.

Berikutnya: [Implementasi Python](implementasi-python.md).
