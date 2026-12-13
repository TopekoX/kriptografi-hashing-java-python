# Java: Kunci dan Cipher

Java sudah menyediakan DES di paket `javax.crypto`, jadi tidak perlu menulis tabel sendiri.

```java
--8<-- "java/DesCipher.java:kunci"
```

| Bagian `DES/CBC/PKCS5Padding` | Arti |
|---|---|
| `DES` | Algoritma |
| `CBC` | Mode operasi |
| `PKCS5Padding` | Cara mengisi blok terakhir |

`KeyGenerator` membuat kunci acak yang aman. Untuk IV dipakai `SecureRandom`, bukan `Random`.

!!! tip
    Tulis transformasi secara lengkap. `Cipher.getInstance("DES")` saja pada penyedia bawaan Java berarti mode **ECB**.

Berikutnya: [Enkripsi dan Dekripsi](java-enkripsi.md).
