# --8<-- [start:rc4]
def rc4(kunci: bytes, data: bytes) -> bytes:
    """Stream cipher RC4. Sudah tidak aman; hanya untuk belajar."""
    s = list(range(256))
    j = 0
    for i in range(256):
        j = (j + s[i] + kunci[i % len(kunci)]) % 256
        s[i], s[j] = s[j], s[i]

    hasil = bytearray()
    i = j = 0
    for byte in data:
        i = (i + 1) % 256
        j = (j + s[i]) % 256
        s[i], s[j] = s[j], s[i]
        hasil.append(byte ^ s[(s[i] + s[j]) % 256])
    return bytes(hasil)
# --8<-- [end:rc4]


def xor(a: bytes, b: bytes) -> bytes:
    return bytes(x ^ y for x, y in zip(a, b))


# --8<-- [start:utama]
if __name__ == "__main__":
    print("Uji RC4:", rc4(b"Key", b"Plaintext").hex().upper())

    kunci, iv = b"kunci", b"\x01\x02\x03"  # IV 24 bit
    p1 = b"PIN ATM saya 4821"
    p2 = b"Halo selamat pagi"
    c1 = rc4(iv + kunci, p1)
    c2 = rc4(iv + kunci, p2)  # IV terulang

    print("c1 XOR c2 = p1 XOR p2 :", xor(c1, c2) == xor(p1, p2))
    print("Jika p2 diketahui, p1 :", xor(xor(c1, c2), p2).decode())
# --8<-- [end:utama]
