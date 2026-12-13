# Java: RC4 dan WEP

Memperagakan bahaya IV yang terulang.

## RC4

```java
--8<-- "java/WepRc4.java:rc4"
```

## Menjalankan

```java
--8<-- "java/WepRc4.java:utama"
```

```bash
java WepRc4.java
```

```text
Uji RC4: BBF316E8D940AF0AD3
c1 XOR c2 = p1 XOR p2 : true
Jika p2 diketahui, p1 : PIN ATM saya 4821
```

Kunci tidak pernah diketahui, tetapi satu pesan yang tertebak sudah membuka pesan lainnya.

??? example "Kode lengkap"
    ```java title="WepRc4.java"
    --8<-- "java/WepRc4.java"
    ```

## Latihan

1. Pada blockchain mini, naikkan tingkat kesulitan menjadi 5 angka nol. Apa yang terjadi pada waktu jalannya?
2. Turunkan `PUTARAN` menjadi 1 lalu ukur waktunya. Apa akibatnya bagi penyerang?
3. Pada jabat tangan mini, apa yang terjadi jika klien tidak memeriksa tanda tangan?

??? tip "Petunjuk"
    1\) Rata-rata sekitar 16 kali lebih lama. 2\) Tiap tebakan jauh lebih murah. 3\) Rentan terhadap *man in the middle*.
