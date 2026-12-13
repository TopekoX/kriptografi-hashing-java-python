# Memeriksa Keutuhan Berkas

Penyedia unduhan sering menampilkan **checksum**, misalnya SHA-256. Penerima menghitung ulang hash berkasnya; jika sama, berkas tidak rusak di perjalanan.

Karena [efek longsor](../hashing/sifat.md), perubahan satu byte saja menghasilkan hash yang sama sekali berbeda.

Git memakai gagasan serupa: setiap *commit* dan berkas dikenali lewat hash isinya.

!!! warning "Checksum saja tidak mencegah pemalsuan"
    Penyerang yang bisa mengganti berkas di situs mungkin juga bisa mengganti checksum-nya. Untuk membuktikan keaslian diperlukan **tanda tangan digital**, atau checksum yang diperoleh lewat saluran tepercaya lain.

Berikutnya: [Blockchain](blockchain.md).
