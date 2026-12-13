# Menghitung Frekuensi di Java

## Teks contoh

Teks yang dianalisis sebaiknya cukup panjang.

```java
--8<-- "java/AnalisisFrekuensi.java:teks"
```

## Method penghitung

```java
--8<-- "java/AnalisisFrekuensi.java:hitung"
```

!!! warning "Isi dengan nol lebih dulu"
    `frekuensi.get(huruf)` mengembalikan `null` jika huruf belum ada. Menambah 1 pada `null` memicu `NullPointerException`.

`LinkedHashMap` dipakai agar urutan alfabet terjaga, sehingga hasil untuk jumlah yang sama selalu konsisten.

## Menampilkan hasil

```java
--8<-- "java/AnalisisFrekuensi.java:tampil"
```

## Menjalankan

```java
--8<-- "java/AnalisisFrekuensi.java:utama"
```

```bash
javac CaesarCipher.java AnalisisFrekuensi.java
java AnalisisFrekuensi
```

```text
Teks asli
A      40 ########################################
spasi  32 ################################
N      27 ###########################
I      20 ####################
E      16 ################
M      11 ###########
S      10 ##########
G       9 #########

Setelah dienkripsi dengan kunci 3
D      40 ########################################
C      32 ################################
Q      27 ###########################
L      20 ####################
H      16 ################
P      11 ###########
V      10 ##########
J       9 #########
```

Berikutnya: [Memecahkan Cipher di Python](pecahkan-python.md).
