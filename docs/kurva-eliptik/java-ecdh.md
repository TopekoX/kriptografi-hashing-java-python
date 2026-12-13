# Java: ECDH

JDK sudah menyediakan ECDH, dan inilah yang sebaiknya dipakai di aplikasi.

```java
--8<-- "java/EcdhStandar.java:ecdh"
--8<-- "java/EcdhStandar.java:utama"
```

```bash
java EcdhStandar.java
```

```text
P-256: kunci sama  : true
P-256: panjang     : 32 byte
```

JDK memeriksa sendiri keabsahan kunci publik.

Berikutnya: [ECDSA](java-ecdsa.md).
