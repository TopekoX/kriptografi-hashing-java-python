# Java: Membuat Kunci

```java
--8<-- "java/PembangkitKunci.java:kunci"
```

- `SecureRandom` adalah CSPRNG bawaan Java.
- `nextInt(batas)` menghasilkan 0 sampai `batas - 1`.
- Objeknya dibuat sekali lalu dipakai ulang.

!!! danger "Jangan `java.util.Random`"
    `Random` adalah LCG. Dari beberapa keluarannya, deretan selanjutnya bisa dihitung.

Berikutnya: [Enkripsi dan Dekripsi](java-enkripsi.md).
