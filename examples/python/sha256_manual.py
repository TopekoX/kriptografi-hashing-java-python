import hashlib
import struct


def prima(n: int) -> list[int]:
    hasil, k = [], 2
    while len(hasil) < n:
        if all(k % p for p in hasil):
            hasil.append(k)
        k += 1
    return hasil


# --8<-- [start:konstanta]
def pecahan(x: float) -> int:
    """32 bit pertama bagian pecahan."""
    return int((x % 1) * 2**32)


K = [pecahan(p ** (1 / 3)) for p in prima(64)]  # akar pangkat tiga
H0 = [pecahan(p ** 0.5) for p in prima(8)]      # akar kuadrat
# --8<-- [end:konstanta]


# --8<-- [start:padding]
def padding(panjang: int) -> bytes:
    """Bit 1, deretan nol, lalu panjang pesan dalam bit (64 bit)."""
    nol = (55 - panjang) % 64
    return b"\x80" + bytes(nol) + (panjang * 8).to_bytes(8, "big")
# --8<-- [end:padding]


# --8<-- [start:kompresi]
def putar(x: int, n: int) -> int:
    return ((x >> n) | (x << (32 - n))) & 0xFFFFFFFF


def kompresi(h: list[int], blok: bytes) -> list[int]:
    w = list(struct.unpack(">16L", blok))
    for i in range(16, 64):  # jadwal pesan
        s0 = putar(w[i - 15], 7) ^ putar(w[i - 15], 18) ^ (w[i - 15] >> 3)
        s1 = putar(w[i - 2], 17) ^ putar(w[i - 2], 19) ^ (w[i - 2] >> 10)
        w.append((w[i - 16] + s0 + w[i - 7] + s1) & 0xFFFFFFFF)

    a, b, c, d, e, f, g, hh = h
    for i in range(64):  # 64 ronde
        s1 = putar(e, 6) ^ putar(e, 11) ^ putar(e, 25)
        ch = (e & f) ^ (~e & g)
        t1 = (hh + s1 + ch + K[i] + w[i]) & 0xFFFFFFFF
        s0 = putar(a, 2) ^ putar(a, 13) ^ putar(a, 22)
        maj = (a & b) ^ (a & c) ^ (b & c)
        t2 = (s0 + maj) & 0xFFFFFFFF
        a, b, c, d, e, f, g, hh = ((t1 + t2) & 0xFFFFFFFF, a, b, c,
                                   (d + t1) & 0xFFFFFFFF, e, f, g)

    return [(x + y) & 0xFFFFFFFF for x, y in zip(h, [a, b, c, d, e, f, g, hh])]
# --8<-- [end:kompresi]


# --8<-- [start:hash]
def proses(h: list[int], data: bytes) -> bytes:
    for i in range(0, len(data), 64):
        h = kompresi(h, data[i:i + 64])
    return struct.pack(">8L", *h)


def sha256(data: bytes) -> bytes:
    return proses(H0, data + padding(len(data)))
# --8<-- [end:hash]


# --8<-- [start:perpanjang]
def perpanjang(tag: bytes, panjang_asli: int, tambahan: bytes):
    """Lanjutkan hash TANPA mengetahui isi aslinya."""
    sisipan = padding(panjang_asli)
    total = panjang_asli + len(sisipan) + len(tambahan)
    h = list(struct.unpack(">8L", tag))  # hash = keadaan dalam
    return sisipan + tambahan, proses(h, tambahan + padding(total))
# --8<-- [end:perpanjang]


def demo_perpanjang() -> None:
    # --8<-- [start:serang]
    kunci = b"rahasia-server"  # penyerang tidak tahu ini
    pesan = b"jumlah=100"
    tag = sha256(kunci + pesan)  # "MAC" yang salah

    lanjutan, tag_baru = perpanjang(tag, len(kunci) + len(pesan), b"&jumlah=999")
    diterima = sha256(kunci + pesan + lanjutan) == tag_baru
    print("Tag baru diterima server:", diterima)
    # --8<-- [end:serang]


# --8<-- [start:utama]
if __name__ == "__main__":
    print("K[0] =", f"{K[0]:08x}", " H0[0] =", f"{H0[0]:08x}")
    print("SHA-256(abc) =", sha256(b"abc").hex())
    cocok = all(sha256(b"a" * n) == hashlib.sha256(b"a" * n).digest()
                for n in range(200))
    print("Cocok dengan pustaka (0-199 byte):", cocok)
    demo_perpanjang()
# --8<-- [end:utama]
