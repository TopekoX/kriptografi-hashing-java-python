# Java: ECDSA

Program ini memakai `buatKunci` dari [`EcdhStandar.java`](java-ecdh.md).

```java
--8<-- "java/EcdsaStandar.java:tanda"
--8<-- "java/EcdsaStandar.java:utama"
```

```bash
javac -d out EcdhStandar.java EcdsaStandar.java
java -cp out EcdsaStandar
```

```text
Pesan asli          : true
Pesan diubah        : false
Kunci publik lain   : false
Tanda tangan ulang sama: false
```

??? example "Kode lengkap"
    ```java title="EcdsaStandar.java"
    --8<-- "java/EcdsaStandar.java"
    ```

## Latihan

1. Pada kurva kecil, hitung $3G$ dengan tangan dari $2G = (6, 3)$.
2. Pada `ecdh.py`, ganti `a` dan `b` kurva kecil menjadi 4 dan 5. Titik bersama apa yang dihasilkan?
3. Ubah satu byte tanda tangan pada `EcdsaStandar`. Apa yang terjadi?

??? tip "Petunjuk"
    1\) $(10, 6)$. 2\) $20G = G = (5, 1)$. 3\) Ditolak: `verify` bernilai `false` atau melempar `SignatureException`.
