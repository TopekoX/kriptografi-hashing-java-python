# Serangan yang Perlu Dikenal

!!! tip "Bahasa sederhananya"
    Stempel yang benar pun bisa diakali lewat cara pemakaian. Ini empat jebakan yang umum.

## Length extension

SHA-256 memproses pesan blok demi blok, dan hasil akhirnya adalah **keadaan dalam** setelah blok terakhir. Jika tag = `SHA256(kunci + pesan)`, penyerang bisa melanjutkan hitungan dari tag itu:

```text
tag lama  = SHA256(kunci + "jumlah=100")
tag baru  = lanjutkan(tag lama, "&jumlah=999")   ← tanpa kunci
```

MD5 dan SHA-1 juga terdampak. SHA-3 tidak, dan HMAC aman karena hash luarnya menutupi keadaan itu.

## Pengiriman ulang (*replay*)

Pesan beserta tag yang sah direkam lalu dikirim lagi. MAC tetap cocok. Pencegahannya: sertakan **nomor urut** atau **cap waktu**, lalu tolak yang sudah pernah diterima.

## Serangan waktu

```text
for i in range(len(tag)):
    if tag[i] != benar[i]: return False   # berhenti lebih awal
```

Makin banyak byte awal yang tepat, makin lama fungsinya berjalan. Penyerang menebak byte demi byte. Gunakan perbandingan berwaktu tetap.

## Membuka sebelum memeriksa

Jika server membuka ciphertext dulu baru memeriksa tag, pesan galatnya bisa membocorkan isi. **Periksa tag lebih dulu.**

## Penjelasan

**Versi sederhana tiap serangan:**

| Serangan | Ibaratnya |
|---|---|
| Length extension | Menambah kalimat di bawah surat yang sudah distempel |
| Replay | Memfotokopi cek asli lalu mencairkannya lagi |
| Serangan waktu | Menebak kode gembok dari bunyi klik tiap angka |
| Membuka sebelum memeriksa | Membuka paket mencurigakan sebelum memeriksa pengirimnya |

**Pencegahan ringkas:** pakai HMAC, sertakan nomor urut, bandingkan dengan fungsi khusus, dan periksa tag sebelum dekripsi.

Berikutnya: [Enkripsi Terautentikasi](aead.md).
