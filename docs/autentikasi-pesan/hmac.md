# HMAC

!!! tip "Bahasa sederhananya"
    HMAC adalah cara **aman** membuat stempel rahasia memakai fungsi hash: kunci diaduk bersama pesan sebanyak dua lapis.

Cara yang tampak wajar, `SHA-256(kunci + pesan)`, ternyata lemah. Pada SHA-256, penyerang yang tahu hasilnya bisa **menyambung** pesan dan menghitung hash baru yang sah tanpa mengetahui kunci (*length extension*).

**HMAC** mengatasinya dengan dua lapis hash:

$$
\text{HMAC}(K, m) = H\big((K' \oplus opad) \,\|\, H((K' \oplus ipad) \,\|\, m)\big)
$$

| Simbol | Arti |
|---|---|
| $K'$ | Kunci yang dijadikan sepanjang blok hash (64 byte) |
| $ipad$ | Byte `0x36` diulang |
| $opad$ | Byte `0x5C` diulang |
| $\|$ | Penyambungan |

## Memeriksa tag

Bandingkan tag dengan fungsi **berwaktu tetap** (`hmac.compare_digest`, `MessageDigest.isEqual`). Perbandingan biasa berhenti di byte pertama yang beda, dan selisih waktunya bisa dimanfaatkan.

## Penjelasan

**Membaca rumus dari dalam ke luar:**

1. Campur kunci dengan pola `ipad`, sambung dengan pesan, lalu di-hash.
2. Campur kunci dengan pola `opad`, sambung dengan hasil langkah 1, lalu di-hash lagi.

**Analogi:** surat dimasukkan ke amplop bersegel, lalu amplop itu dimasukkan ke amplop bersegel kedua. Orang luar tidak bisa menambahi isi surat tanpa merusak segel luar.

Dalam program Anda tidak perlu menulis rumus ini; cukup panggil `hmac` di Python atau `Mac` di Java.

Berikutnya: [Serangan](serangan.md).
