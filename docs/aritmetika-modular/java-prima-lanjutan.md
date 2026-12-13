# Java: Fermat dan Miller-Rabin

Bilangan besar memakai `BigInteger`, yang menyediakan `modPow`.

## Uji Fermat

```java
--8<-- "java/PrimaLanjutan.java:fermat"
```

## Uji Miller-Rabin

```java
--8<-- "java/PrimaLanjutan.java:millerrabin"
```

## Menjalankan

```java
--8<-- "java/PrimaLanjutan.java:utama"
```

```bash
java PrimaLanjutan.java
```

```text
Basis yang tertipu pada 561, dari 558
  Fermat      : 318
  Miller-Rabin: 8
618970019642690137449562111 -> mungkin prima
162259276829213363391578010288127 -> mungkin prima
1427247692705959880439315947500961989719490561 -> komposit
```

Untuk pemakaian nyata, `BigInteger` sudah menyediakan `isProbablePrime` dan `BigInteger.probablePrime(bit, random)`.

??? example "PrimaLanjutan.java"
    ```java
    --8<-- "java/PrimaLanjutan.java"
    ```

Berikutnya: [Faktorisasi](java-faktorisasi.md).
