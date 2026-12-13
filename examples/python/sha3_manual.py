import hashlib

RATE = 136  # byte; kapasitas 1600/8 - 136 = 64 byte


# --8<-- [start:permutasi]
def putar(x: int, n: int) -> int:
    return ((x << n) | (x >> (64 - n))) & (2**64 - 1)


def keccak_f(a: list[int]) -> list[int]:
    """a berisi 25 lajur 64 bit; lajur (x, y) ada di indeks x + 5*y."""
    r = 1
    for _ in range(24):
        # theta: campur antar kolom
        c = [a[x] ^ a[x + 5] ^ a[x + 10] ^ a[x + 15] ^ a[x + 20] for x in range(5)]
        d = [c[(x - 1) % 5] ^ putar(c[(x + 1) % 5], 1) for x in range(5)]
        a = [a[i] ^ d[i % 5] for i in range(25)]

        # rho dan pi: putar bit lalu pindahkan lajur
        x, y, lajur = 1, 0, a[1]
        for t in range(24):
            x, y = y, (2 * x + 3 * y) % 5
            lajur, a[x + 5 * y] = a[x + 5 * y], putar(lajur, (t + 1) * (t + 2) // 2 % 64)

        # chi: satu-satunya langkah tidak linear
        a = [a[i] ^ (~a[(i + 1) % 5 + i // 5 * 5] & a[(i + 2) % 5 + i // 5 * 5])
             for i in range(25)]

        # iota: konstanta ronde agar tiap ronde berbeda
        for j in range(7):
            r = ((r << 1) ^ ((r >> 7) * 0x71)) % 256
            if r & 2:
                a[0] ^= 1 << ((1 << j) - 1)
    return a
# --8<-- [end:permutasi]


# --8<-- [start:spons]
def sha3_256(data: bytes) -> bytes:
    # padding: bit akhiran SHA-3, nol, lalu bit penutup
    isi = bytearray(data + b"\x06" + bytes(RATE - 1 - len(data) % RATE))
    isi[-1] |= 0x80

    a = [0] * 25
    for mulai in range(0, len(isi), RATE):  # menyerap
        for i in range(RATE // 8):
            a[i] ^= int.from_bytes(isi[mulai + 8 * i:mulai + 8 * i + 8], "little")
        a = keccak_f(a)

    return b"".join(x.to_bytes(8, "little") for x in a[:4])  # memeras
# --8<-- [end:spons]


# --8<-- [start:utama]
if __name__ == "__main__":
    print("SHA3-256(abc) =", sha3_256(b"abc").hex())
    cocok = all(sha3_256(b"a" * n) == hashlib.sha3_256(b"a" * n).digest()
                for n in range(300))
    print("Cocok dengan pustaka (0-299 byte):", cocok)
    x, y = sha3_256(b"Halo"), sha3_256(b"halo")
    beda = bin(int.from_bytes(x, "big") ^ int.from_bytes(y, "big")).count("1")
    print("Bit berbeda Halo/halo:", beda, "dari 256")
# --8<-- [end:utama]
