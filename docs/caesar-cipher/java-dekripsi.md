# Java: Dekripsi

```java
--8<-- "java/CaesarCipher.java:dekripsi"
```

Ciphertext sudah berhuruf besar, jadi tidak perlu diubah lagi. Indeks **dikurangi** kunci.

## Jebakan operator `%`

Di Java, hasil `%` mengikuti tanda bilangan yang dibagi:

```java
System.out.println((1 - 3) % 27);             // -2
System.out.println(Math.floorMod(1 - 3, 27)); // 25
```

Jika dekripsi ditulis seperti ini:

```java
int asal = (indeks - kunci) % ALFABET.length(); // SALAH
```

maka `ALFABET.charAt(-2)` melempar `StringIndexOutOfBoundsException`. `Math.floorMod` menyelesaikannya, karena hasilnya selalu berada di antara 0 dan 26 untuk pembagi 27.

Berikutnya: [Pengujian](java-pengujian.md).
