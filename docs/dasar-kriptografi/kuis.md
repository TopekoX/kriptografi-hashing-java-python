# Kuis

Jawab dulu sendiri, lalu klik pertanyaan untuk melihat jawabannya.

??? question "1. Apa perbedaan plaintext dan ciphertext?"
    Plaintext adalah data asli yang bisa dipakai langsung. Ciphertext adalah hasil enkripsinya, yang harus didekripsi dengan kunci sebelum bisa dipakai.

??? question "2. Apakah Base64 termasuk enkripsi?"
    Bukan. Base64 adalah encoding. Tidak ada kunci, dan siapa pun bisa mengembalikannya.

??? question "3. Mengapa enkripsi simetris disebut simetris?"
    Karena kunci yang sama dipakai untuk enkripsi dan dekripsi.

??? question "4. Berapa kunci simetris untuk 10 pengguna agar tiap pasangan punya kunci sendiri?"
    $\frac{10 \times 9}{2} = 45$ kunci.

??? question "5. Alice ingin mengirim pesan rahasia kepada Bob dengan enkripsi asimetris. Kunci mana yang dipakai Alice?"
    Public key milik Bob. Bob membukanya dengan private key miliknya.

??? question "6. Mengapa HTTPS tidak memakai enkripsi asimetris saja untuk semua data?"
    Karena jauh lebih lambat. Asimetris dipakai di awal untuk menyepakati kunci, selanjutnya data dienkripsi secara simetris.

??? question "7. Apa yang harus dirahasiakan menurut prinsip Kerckhoffs?"
    Kuncinya. Sistem harus tetap aman walaupun algoritmanya diketahui.

## Latihan

1. Ubah pesan dan kunci pada `Pengantar.java` atau `pengantar.py`. Apa yang terjadi jika kuncinya 0?
2. Buat program yang mencoba semua kunci 0–255 untuk membuka ciphertext `YktGRQpoRUg=`.
3. Pada RSA mini, ganti pesan menjadi 123. Apakah dekripsinya tetap benar? Lalu coba 4000 dan jelaskan hasilnya.

??? tip "Petunjuk latihan"
    1. XOR dengan 0 tidak mengubah apa pun, sehingga ciphertext sama dengan plaintext.
    2. Dekode Base64, lalu lakukan perulangan `0..255` dan cari hasil yang terbaca.
    3. Pesan harus lebih kecil dari $n = 3233$. Untuk 4000, hasil dekripsinya $4000 \bmod 3233 = 767$.
