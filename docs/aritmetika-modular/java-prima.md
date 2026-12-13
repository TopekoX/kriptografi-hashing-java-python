# Java: Uji Prima Naif

Coba bagi sampai akar bilangan.

## Fungsi

```java
--8<-- "java/Prima.java:naif"
```

Syarat `pembagi <= n / pembagi` sama artinya dengan `pembagi * pembagi <= n`, tetapi tidak bisa meluap.

## Menjalankan

```java
--8<-- "java/Prima.java:utama"
```

```bash
java Prima.java
```

```text
Prima sampai 50: [2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47]
25 komposit
97 prima
6943 komposit
2147483647 prima
```

??? example "Prima.java"
    ```java
    --8<-- "java/Prima.java"
    ```

Berikutnya: [Fermat dan Miller-Rabin](java-prima-lanjutan.md).
