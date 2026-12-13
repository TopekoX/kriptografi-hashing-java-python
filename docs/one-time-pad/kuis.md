# Kuis One-Time Pad

??? question "1. Sebutkan syarat agar OTP aman sempurna."
    Kunci benar-benar acak, sepanjang pesan, dipakai sekali, dan dirahasiakan.

??? question "2. Berapa hasil 1011 XOR 0110?"
    `1101`

??? question "3. Mengapa fungsi enkripsi dan dekripsi XOR sama?"
    Karena XOR adalah involusi: $(P \oplus K) \oplus K = P$.

??? question "4. Apa akibatnya jika kunci dipakai dua kali?"
    $C_1 \oplus C_2 = P_1 \oplus P_2$, sehingga kunci tersingkir dan isi kedua pesan bisa dianalisis.

??? question "5. Mengapa kunci berupa kalimat dari buku tidak boleh dipakai?"
    Kalimat punya pola bahasa, jadi tidak acak.

Berikutnya: [Bilangan Acak](bilangan-acak.md).
