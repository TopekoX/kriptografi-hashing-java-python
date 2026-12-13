import struct


# --8<-- [start:seperempat]
def putar(x: int, n: int) -> int:
    return ((x << n) | (x >> (32 - n))) & 0xFFFFFFFF


def seperempat_ronde(s: list[int], a, b, c, d) -> None:
    """Hanya tambah, XOR, dan putar."""
    for x, y, z, n in ((a, b, d, 16), (c, d, b, 12), (a, b, d, 8), (c, d, b, 7)):
        s[x] = (s[x] + s[y]) & 0xFFFFFFFF
        s[z] = putar(s[z] ^ s[x], n)
# --8<-- [end:seperempat]


# --8<-- [start:blok]
def blok_chacha(kunci: bytes, penghitung: int, nonce: bytes) -> bytes:
    """64 byte aliran kunci dari kunci 32 byte dan nonce 12 byte."""
    awal = [0x61707865, 0x3320646E, 0x79622D32, 0x6B206574,  # konstanta
            *struct.unpack("<8L", kunci), penghitung,
            *struct.unpack("<3L", nonce)]
    s = awal.copy()
    for _ in range(10):  # 10 x 2 = 20 ronde
        for k in range(4):  # ronde kolom
            seperempat_ronde(s, k, k + 4, k + 8, k + 12)
        for k in range(4):  # ronde diagonal
            seperempat_ronde(s, k, 4 + (k + 1) % 4, 8 + (k + 2) % 4,
                             12 + (k + 3) % 4)
    return struct.pack("<16L", *((x + y) & 0xFFFFFFFF for x, y in zip(s, awal)))


def chacha20(data: bytes, kunci: bytes, nonce: bytes, penghitung=1) -> bytes:
    """Enkripsi dan dekripsi adalah operasi yang sama."""
    hasil = bytearray()
    for i in range(0, len(data), 64):
        aliran = blok_chacha(kunci, penghitung + i // 64, nonce)
        hasil += bytes(x ^ y for x, y in zip(data[i:i + 64], aliran))
    return bytes(hasil)
# --8<-- [end:blok]


# --8<-- [start:utama]
if __name__ == "__main__":
    kunci = bytes(range(32))  # contoh; kunci asli harus acak
    nonce = bytes.fromhex("000000000000004a00000000")
    pesan = b"Ladies and Gentlemen of the class of '99: cipher aliran."

    sandi = chacha20(pesan, kunci, nonce)
    print("Ciphertext:", sandi[:24].hex())
    print("Panjang   :", len(pesan), "->", len(sandi))
    print("Dekripsi  :", chacha20(sandi, kunci, nonce).decode())
# --8<-- [end:utama]
