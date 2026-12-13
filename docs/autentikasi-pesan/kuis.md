# Kuis

??? question "1. Mengapa hash biasa tidak cukup untuk membuktikan keaslian?"
    Siapa pun bisa menghitungnya, termasuk penyerang.

??? question "2. Bisakah Bob membuktikan ke pihak ketiga bahwa Alice mengirim pesan ber-MAC?"
    Tidak, karena Bob juga memegang kuncinya.

??? question "3. Mengapa SHA-256(kunci + pesan) lemah?"
    Rentan terhadap length extension.

??? question "4. Urutan mana yang dianjurkan?"
    Encrypt-then-MAC, atau langsung memakai AEAD.

??? question "5. Apa yang dilindungi associated data?"
    Keutuhannya, bukan kerahasiaannya.

Berikutnya: [Implementasi Python](implementasi-python.md).
