# Implementasi Java

Program di halaman ini memakai `OneTimePad`, `PembangkitKunci`, `DetektorBahasa`, dan `PemrosesFile` dari bab sebelumnya. Jalankan dari folder `examples/java`.

## 1. Mencoba semua kunci

```java
--8<-- "java/SemuaKunci.java:coba"
```

```java
--8<-- "java/SemuaKunci.java:utama"
```

```bash
javac OneTimePad.java PembangkitKunci.java PemrosesFile.java SemuaKunci.java
java SemuaKunci
```

```text
Ciphertext        : NVE
Hasil berbeda     : 19683
Kata 3 huruf      : 20 dari 20
Contoh            : ADA AIR AKU APA DAN DIA DUA HAL
```

## 2. Menyerang kunci dari seed lemah

```java
--8<-- "java/SeedLemah.java:kunci"
```

```java
--8<-- "java/SeedLemah.java:serang"
```

```java
--8<-- "java/SeedLemah.java:utama"
```

```bash
javac OneTimePad.java PembangkitKunci.java PemrosesFile.java DetektorBahasa.java SeedLemah.java
java SeedLemah
```

```text
Ciphertext: XGODKQQBTGPMMN AWYBNCGGWDVN QAMDBYGUPNB
Seed 4271: PESAN RAHASIA HARUS DIJAGA DENGAN KUNCI
```

Ciphertext-nya berbeda dari versi Python karena rumus PRNG kedua bahasa berbeda, tetapi kelemahannya sama.

## 3. Menyerang kunci yang dipakai ulang

```java
--8<-- "java/KunciUlang.java:selisih"
```

```java
--8<-- "java/KunciUlang.java:utama"
```

```bash
javac OneTimePad.java PembangkitKunci.java KunciUlang.java
java KunciUlang
```

```text
Posisi 0: KIRIM B
Posisi 1: WEZ GIP
Posisi 2: SMQUPWJ
Posisi 3:  DKCCQU
Posisi 4: RYTQXAC
Posisi 5: LGGKHJ 
Posisi 6: UUAVQGK
Posisi 7: HOLDNR 
Posisi 8: BZUAYGS
Posisi 9: MHRLNZS
```

??? example "Kode lengkap"
    ```java title="SemuaKunci.java"
    --8<-- "java/SemuaKunci.java"
    ```

    ```java title="SeedLemah.java"
    --8<-- "java/SeedLemah.java"
    ```

    ```java title="KunciUlang.java"
    --8<-- "java/KunciUlang.java"
    ```

## Latihan

1. Ganti dugaan pada serangan kunci ulang menjadi `KIRIM BEKAL `. Apa yang muncul pada posisi 0?
2. Ganti `Random` pada serangan seed dengan `SecureRandom`. Mengapa `cariSeed` tidak lagi berhasil?
3. Perbesar batas seed menjadi 1.000.000. Bagaimana waktu jalannya?

??? tip "Petunjuk latihan 1"
    Muncul lanjutan pesan pertama: `SERANG PAGI `.
