# Kriptografi dan Hashing di Java dan Python

Materi belajar kriptografi dan hashing dengan contoh implementasi dalam bahasa Java dan Python. Situs dibangun dengan [MkDocs](https://www.mkdocs.org/) dan [Material for MkDocs](https://squidfunk.github.io/mkdocs-material/).

**Situs:** https://topekox.my.id/kriptografi-hashing-java-python/

Tiap bab berisi teori dengan penjelasan untuk pemula, contoh hitungan manual, ilustrasi, kuis, serta program Java dan Python yang bisa dijalankan.

## Isi materi

| Kelompok | Bab |
|---|---|
| Pengantar | Dasar-Dasar Kriptografi |
| Kriptografi simetris | Caesar Cipher, Memecahkan Caesar Cipher, Deteksi Bahasa, Vigenère Cipher, Memecahkan Vigenère Cipher, Substitusi dan Transposisi, One-Time Pad, Memecahkan One-Time Pad, DES, Memecahkan DES, AES, Memecahkan AES, Mode Operasi, Cipher Aliran, Autentikasi Pesan |
| Kriptografi asimetris | Kriptografi Asimetris, Aritmetika Modular, Diffie-Hellman, Memecahkan Diffie-Hellman, ElGamal, RSA, Memecahkan RSA, Kurva Eliptik, Memecahkan Kurva Eliptik, Tanda Tangan Digital, Sertifikat dan PKI, Kriptografi Pasca-Kuantum |
| Hashing | Hashing, SHA-256, SHA-3, Memecahkan Hash, Turunan Kunci, Pohon Merkle |
| Penerapan | Penerapan Kriptografi, Kode OTP (2FA), Token Login (JWT), SSH, Enkripsi Ujung ke Ujung |

## Menjalankan contoh kode

Contoh kode hanya memakai pustaka bawaan, jadi tidak ada paket yang perlu dipasang. Dibutuhkan JDK 17 atau lebih baru dan Python 3.9 atau lebih baru.

```bash
cd examples/java && java CaesarCipher.java
cd examples/python && python3 caesar.py
```

Program di repo ini dibuat untuk belajar. Jangan dipakai untuk mengamankan data sungguhan.

## Membangun situs

Bagian ini hanya untuk menjalankan atau mengubah situsnya. Membutuhkan Python 3.12 atau lebih baru.

Linux/macOS:

```bash
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
```

Windows PowerShell:

```powershell
python -m venv .venv
.venv\Scripts\Activate.ps1
pip install -r requirements.txt
```

## Pengembangan lokal

```bash
mkdocs serve            # http://127.0.0.1:8000 dengan live reload
mkdocs build --strict   # hasil di site/; gagal jika ada tautan rusak atau peringatan
```

## Struktur project

```
mkdocs.yml        identitas situs, tema, navigasi, ekstensi
requirements.txt
docs/             halaman yang dipublikasikan
  index.md        beranda
  stylesheets/    penyesuaian tampilan
  javascripts/    konfigurasi MathJax dan Mermaid
  assets/images/  ilustrasi
  assets/vendor/  library Mermaid (disertakan di repo)
examples/         kode sumber contoh, disisipkan ke halaman lewat snippet
```

## Menulis materi

1. Buat file `docs/<bagian>/<halaman>.md` yang diawali satu judul `# Judul`.
2. Daftarkan halaman tersebut di `nav:` pada `mkdocs.yml`.

### Kode Java dan Python

Simpan kode sumber di `examples/`, lalu sisipkan dengan snippet. Path ditulis relatif terhadap `examples/`. Gunakan tab agar pembaca bisa memilih bahasa:

````markdown
=== "Java"

    ```java title="Sha256.java"
    --8<-- "java/Sha256.java"
    ```

=== "Python"

    ```python title="sha256.py"
    --8<-- "python/sha256.py"
    ```
````

Nama file di atas hanya contoh. Build akan gagal jika file yang disisipkan tidak ada.

### Rumus matematika

Gunakan `$...$` untuk rumus dalam baris dan `$$...$$` untuk rumus terpisah:

```markdown
Enkripsi RSA: $c = m^e \bmod n$
```

MathJax dimuat dari CDN, sehingga rumus membutuhkan koneksi internet.

### Diagram

````markdown
```mermaid
flowchart LR
    A[Pesan] --> B[Fungsi hash] --> C[Digest]
```
````

Mermaid disertakan di repo dan tidak membutuhkan koneksi internet.

### Catatan dan peringatan

```markdown
!!! warning "Perhatian"
    Jangan gunakan MD5 atau SHA-1 untuk keperluan keamanan.
```

## Publikasi ke GitHub Pages

1. Commit dan push perubahan ke branch `main`.
2. Jalankan `mkdocs gh-deploy --strict`. Perintah ini membangun situs dan mendorongnya ke branch `gh-pages`.

Jika situs belum muncul, buka **Settings → Pages** di GitHub, pilih **Deploy from a branch**, lalu branch `gh-pages` folder root.

## Catatan

Material for MkDocs akan berhenti didukung pada 5 Mei 2027 (diberitahukan saat build). Pengembang menyarankan [Zensical](https://zensical.org/docs/compatibility/mkdocs/migration/) sebagai penerusnya.

## Lisensi

Dirilis di bawah [Lisensi MIT](LICENSE). Library Mermaid di `docs/assets/vendor/mermaid/` juga berlisensi MIT dan menyertakan file `LICENSE` sendiri.
