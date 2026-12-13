# Implementasi Java

## Jumlah kunci

```java
--8<-- "java/PintuSatuArah.java:kunci"
```

## Faktorisasi dengan coba bagi

```java
--8<-- "java/PintuSatuArah.java:faktor"
```

## Menjalankan

```java
--8<-- "java/PintuSatuArah.java:utama"
```

```bash
java PintuSatuArah.java
```

```text
       10 orang | simetris           45 | asimetris       20
     1000 orang | simetris       499500 | asimetris     2000
  1000000 orang | simetris 499999500000 | asimetris  2000000

6943 = 53 x 131 | percobaan: 52
  waktu: 0.0000 detik
1022117 = 1009 x 1013 | percobaan: 1008
  waktu: 0.0000 detik
10002200057 = 100003 x 100019 | percobaan: 100002
  waktu: 0.0019 detik
100000980001501 = 10000019 x 10000079 | percobaan: 10000018
  waktu: 0.0665 detik
```

??? example "PintuSatuArah.java"
    ```java
    --8<-- "java/PintuSatuArah.java"
    ```

## Latihan

1. Tambahkan pasangan prima 100000007 dan 100000037. Perkirakan waktunya sebelum dijalankan.
2. Ubah `faktorkan` agar hanya mencoba 2 dan bilangan ganjil. Berapa kali lebih cepat?
3. Mengapa perbaikan pada latihan 2 tidak berarti banyak untuk bilangan ratusan digit?

??? tip "Petunjuk"
    1\) Sekitar 10 kali pasangan terakhir. 2\) Sekitar dua kali. 3\) Percobaannya tetap tumbuh secara eksponensial terhadap panjang bilangan.
