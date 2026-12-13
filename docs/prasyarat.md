# Prasyarat

Halaman ini berisi hal yang perlu disiapkan sebelum mulai belajar.

## Pengetahuan awal

| Bidang | Yang perlu dikuasai |
|---|---|
| Pemrograman | Variabel, percabangan, perulangan, fungsi, *array* atau *list* |
| Java atau Python | Dasar-dasar salah satunya; tidak harus keduanya |
| Matematika | Operasi hitung, sisa bagi, dan pangkat |
| Terminal | Berpindah folder dan menjalankan perintah |

Anda **tidak perlu** pernah belajar kriptografi. Bilangan biner, [XOR](one-time-pad/xor.md), dan [aritmetika modular](aritmetika-modular/index.md) dijelaskan di dalam materi.

## Perangkat lunak

| Perangkat | Versi minimal | Keterangan |
|---|---|---|
| JDK | 17 | Untuk contoh Java |
| Python | 3.9 | Untuk contoh Python |
| Editor kode | bebas | Misalnya VS Code atau IntelliJ IDEA |
| Git | bebas | Untuk mengunduh kode contoh (opsional) |

Contoh kode hanya memakai **pustaka bawaan** Java dan Python, jadi tidak ada paket tambahan yang harus dipasang.

## Memeriksa instalasi

=== "Java"

    ```bash
    java -version
    javac -version
    ```

=== "Python"

    ```bash
    python3 --version
    ```

Di Windows, perintah Python biasanya `python` atau `py`, bukan `python3`.

## Mendapatkan kode contoh

```bash
git clone https://github.com/TopekoX/kriptografi-hashing-java-python.git
cd kriptografi-hashing-java-python
```

Tanpa Git, unduh berkas ZIP dari halaman repositori lewat tombol **Code**.

## Menjalankan kode contoh

Jalankan program **dari folder bahasanya**, karena beberapa program membaca berkas di `examples/data`.

=== "Java"

    Program yang berdiri sendiri bisa langsung dijalankan:

    ```bash
    cd examples/java
    java CaesarCipher.java
    ```

    Program yang memakai kelas dari berkas lain harus dikompilasi dulu:

    ```bash
    javac -d out *.java
    java -cp out PecahkanOtomatis
    ```

=== "Python"

    ```bash
    cd examples/python
    python3 caesar.py
    ```

## Cara belajar

1. Ikuti bab secara berurutan; bab belakang memakai konsep dan kode bab sebelumnya.
2. Baca teorinya, lalu jalankan sendiri contoh kodenya.
3. Ubah nilai masukan dan amati hasilnya.
4. Kerjakan kuis dan latihan sebelum membuka jawabannya.

!!! warning "Untuk belajar"
    Banyak kode di sini sengaja dibuat sederhana, bahkan memakai algoritma yang sudah tidak aman. Jangan dipakai untuk melindungi data sungguhan. Teknik pemecahan sandi hanya boleh diterapkan pada data milik sendiri atau yang Anda diizinkan untuk menguji.

Mulai dari: [Dasar-Dasar Kriptografi](dasar-kriptografi/index.md).
