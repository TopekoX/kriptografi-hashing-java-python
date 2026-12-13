# Implementasi Java

ChaCha20 tersedia di JDK sejak versi 11.

```java
--8<-- "java/ChaChaDemo.java:chacha"
--8<-- "java/ChaChaDemo.java:utama"
```

```bash
java ChaChaDemo.java
```

```text
Ciphertext: 6e2e359a2568f98041ba0728dd0d6981e97e7aec1d4360c2
Panjang   : 56 -> 56
Dekripsi  : Ladies and Gentlemen of the class of '99: cipher aliran.
```

## Latihan

1. Enkripsi 100 byte. Berapa panjang ciphertext-nya?
2. Ubah satu bit nonce. Apa yang terjadi pada ciphertext?

??? tip "Petunjuk"
    1\) 100 byte. 2\) Seluruhnya berubah.
