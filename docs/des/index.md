# Data Encryption Standard (DES)

**DES** adalah cipher blok simetris yang dikembangkan di IBM pada awal 1970-an (Horst Feistel salah satu perancang utamanya) dan menjadi standar pemerintah AS pada 1977. Ini cipher **modern** pertama yang kita pelajari.

!!! danger "DES sudah tidak aman"
    Kuncinya terlalu pendek dan bisa dicoba semuanya. Pelajari DES untuk memahami cara kerja cipher blok. Untuk melindungi data sungguhan, gunakan **AES** (misalnya mode GCM).

## Isi bab

**Teori**

1. [Apa itu DES?](apa-itu-des.md)
2. [Struktur Feistel](feistel.md)
3. [Permutasi dan Subkunci](subkunci.md)
4. [Fungsi Ronde dan S-box](fungsi-ronde.md)
5. [Dekripsi](dekripsi.md)
6. [Mode Operasi dan Padding](mode-padding.md)
7. [Kuis](kuis.md)

**Implementasi Python**

1. [Bit dan Subkunci](python-subkunci.md)
2. [Enkripsi Satu Blok](python-blok.md)
3. [Mode dan Padding](python-mode.md)

**Implementasi Java**

1. [Kunci dan Cipher](java-cipher.md)
2. [Enkripsi dan Dekripsi](java-enkripsi.md)
3. [Mode Operasi](java-mode.md)
