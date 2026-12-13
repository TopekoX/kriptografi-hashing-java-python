from aes import enkripsi_blok
from aes_mode import dekripsi_cbc, enkripsi_cbc, potong


def xor(a: bytes, b: bytes) -> bytes:
    return bytes(x ^ y for x, y in zip(a, b))


# --8<-- [start:cfb]
def cfb(data: bytes, kunci: bytes, iv: bytes, buka=False) -> bytes:
    umpan, hasil = iv, b""
    for blok in potong(data):
        keluar = xor(blok, enkripsi_blok(umpan, kunci))
        umpan = blok if buka else keluar  # selalu ciphertext
        hasil += keluar
    return hasil
# --8<-- [end:cfb]


# --8<-- [start:ofb]
def ofb(data: bytes, kunci: bytes, iv: bytes) -> bytes:
    umpan, hasil = iv, b""
    for blok in potong(data):
        umpan = enkripsi_blok(umpan, kunci)  # tidak bergantung pada pesan
        hasil += xor(blok, umpan)
    return hasil
# --8<-- [end:ofb]


# --8<-- [start:ctr]
def ctr(data: bytes, kunci: bytes, awal: bytes) -> bytes:
    nilai, hasil = int.from_bytes(awal, "big"), b""
    for i, blok in enumerate(potong(data)):
        penghitung = ((nilai + i) % (1 << 128)).to_bytes(16, "big")
        hasil += xor(blok, enkripsi_blok(penghitung, kunci))
    return hasil
# --8<-- [end:ctr]


# --8<-- [start:ubah]
def balik(data: bytes, posisi: int, lama: str, baru: str) -> bytes:
    """Penyerang mengubah ciphertext TANPA mengetahui kunci."""
    hasil = bytearray(data)
    for i, (a, b) in enumerate(zip(lama.encode(), baru.encode())):
        hasil[posisi + i] ^= a ^ b
    return bytes(hasil)
# --8<-- [end:ubah]


# --8<-- [start:utama]
if __name__ == "__main__":
    kunci = b"contoh-kunci-16b"  # contoh saja; kunci dan IV asli harus acak
    iv = bytes(range(16))
    pesan = b"KIRIM UANG 100 RIBU KE REKENING BUDI"

    print("CFB:", cfb(pesan, kunci, iv).hex()[:32])
    print("OFB:", ofb(pesan, kunci, iv).hex()[:32])
    print("CTR:", ctr(pesan, kunci, iv).hex()[:32])
    print("CBC:", enkripsi_cbc(pesan, kunci, iv).hex()[:32])
    print("CTR dibuka:", ctr(ctr(pesan, kunci, iv), kunci, iv).decode())

    print("Mengubah ciphertext:")
    c = balik(ctr(pesan, kunci, iv), 11, "100", "999")
    print("  CTR     :", ctr(c, kunci, iv).decode())
    # Pada CBC, mengubah IV mengubah blok pertama plaintext
    iv_palsu = balik(iv, 11, "100", "999")
    print("  CBC (IV):",
          dekripsi_cbc(enkripsi_cbc(pesan, kunci, iv), kunci, iv_palsu).decode())
# --8<-- [end:utama]
