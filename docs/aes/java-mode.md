# Java: Mode Operasi

```java
--8<-- "java/ModeAes.java:utama"
```

```bash
java ModeAes.java
```

```text
ECB:
  78b0d3341ed6c593865f89d4a198f07f
  78b0d3341ed6c593865f89d4a198f07f
  bdc5cc8de2264d25da6ea4411ac6a9d0
CBC:
  f9c20b50a7990df1e954bea0eb38725c
  dbd8c371f14dc516d9e6fc99cc856bc8
  bb7207358e802a7620edca91644e3ac9
Dekripsi: TRANSFER 1000000TRANSFER 1000000
```

Baris ECB **sama persis** dengan [versi Python](python-mode.md).

??? example "ModeAes.java"
    ```java
    --8<-- "java/ModeAes.java"
    ```

Berikutnya: [GCM dan Kata Sandi](java-gcm.md).
