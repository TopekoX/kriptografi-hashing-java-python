# Java: Kata Sandi dan Berkas

Jalankan dari folder `examples/java`. PBKDF2 tersedia lewat `SecretKeyFactory`.

## Menyimpan dan memeriksa

```java
--8<-- "java/SandiSimpan.java:simpan"
```

## Menebak hash polos

```java
--8<-- "java/SandiSimpan.java:kamus"
```

## Sidik jari berkas

```java
--8<-- "java/SandiSimpan.java:berkas"
```

## Menjalankan

```java
--8<-- "java/SandiSimpan.java:utama"
```

```bash
java SandiSimpan.java
```

```text
1. SHA-256 polos
   Sandi sama, hash sama : true
   Hasil tebakan         : rahasia
2. PBKDF2 dengan salt
   Sandi sama, hash sama : false
   Sandi benar diterima  : true
   Sandi salah diterima  : false
3. Keutuhan berkas
   SHA-256 : 25dd28f41c11b4e7d439c66d7eef6200...
   Masih sama setelah diubah: false
```

Program membuat berkas `contoh.txt` di folder saat ini.

??? example "Kode lengkap"
    ```java title="SandiSimpan.java"
    --8<-- "java/SandiSimpan.java"
    ```

Berikutnya: [Blockchain Mini](java-blockchain.md).
