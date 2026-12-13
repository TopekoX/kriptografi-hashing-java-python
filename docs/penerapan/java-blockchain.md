# Java: Blockchain Mini

Model sederhana untuk melihat sambungan hash dan *proof of work*.

## Membuat dan menambang blok

```java
--8<-- "java/BlockchainMini.java:blok"
```

## Memeriksa rantai

```java
--8<-- "java/BlockchainMini.java:periksa"
```

## Menjalankan

```java
--8<-- "java/BlockchainMini.java:utama"
```

```bash
java BlockchainMini.java
```

```text
Blok 0: nonce=274722  hash=000002116bc15abcf5c3...
Blok 1: nonce=30827   hash=0000c543687739ca635c...
Blok 2: nonce=147112  hash=00007c19df7511f0ff42...
Rantai sah          : true
Setelah data diubah : false
Blok 1 ditambang ulang: false
```

Setelah blok 1 ditambang ulang, rantai **tetap tidak sah**: blok 2 masih menunjuk hash lama. Penyerang harus menambang ulang semua blok sesudahnya.

??? example "Kode lengkap"
    ```java title="BlockchainMini.java"
    --8<-- "java/BlockchainMini.java"
    ```

Berikutnya: [Jabat Tangan Mini](java-tls.md).
