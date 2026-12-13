import hashlib
import secrets
from math import gcd

Q, N, M = 3329, 16, 64


def sha(data: bytes) -> bytes:
    return hashlib.sha256(data).digest()


# --8<-- [start:shor]
def periode(a: int, n: int) -> int:
    """Bagian yang dipercepat komputer kuantum; di sini dicoba satu per satu."""
    r, x = 1, a % n
    while x != 1:
        x = x * a % n
        r += 1
    return r


def faktor_dari_periode(a: int, n: int):
    r = periode(a, n)
    if r % 2 == 0:
        p = gcd(pow(a, r // 2, n) - 1, n)
        if 1 < p < n:
            return f"r = {r}, faktor {min(p, n // p)} dan {max(p, n // p)}"
    return f"r = {r}, coba a lain"
# --8<-- [end:shor]


# --8<-- [start:lamport]
def bit_pesan(pesan: bytes) -> list[int]:
    h = sha(pesan)
    return [(h[i // 8] >> (7 - i % 8)) & 1 for i in range(256)]


def kunci_lamport(benih: bytes):
    privat = [[sha(benih + i.to_bytes(2, "big") + bytes([b])) for b in (0, 1)]
              for i in range(256)]
    publik = [[sha(x) for x in pasangan] for pasangan in privat]
    return privat, publik


def tanda_lamport(pesan: bytes, privat):
    return [privat[i][b] for i, b in enumerate(bit_pesan(pesan))]


def periksa_lamport(pesan: bytes, ttd, publik) -> bool:
    return all(sha(x) == publik[i][b]
               for i, (x, b) in enumerate(zip(ttd, bit_pesan(pesan))))
# --8<-- [end:lamport]


# --8<-- [start:lwe]
def kunci_lwe():
    s = [secrets.randbelow(Q) for _ in range(N)]  # rahasia
    a = [[secrets.randbelow(Q) for _ in range(N)] for _ in range(M)]
    # b = A s + galat kecil (-1, 0, atau 1)
    b = [(sum(x * y for x, y in zip(baris, s)) + secrets.randbelow(3) - 1) % Q
         for baris in a]
    return s, (a, b)


def enkripsi_bit(bit: int, publik):
    a, b = publik
    pilih = [i for i in range(M) if secrets.randbelow(2)]
    u = [sum(a[i][j] for i in pilih) % Q for j in range(N)]
    v = (sum(b[i] for i in pilih) + bit * (Q // 2)) % Q
    return u, v


def dekripsi_bit(sandi, s) -> int:
    u, v = sandi
    d = (v - sum(x * y for x, y in zip(u, s))) % Q
    return 1 if Q // 4 < d < 3 * Q // 4 else 0  # dekat q/2 atau dekat 0?
# --8<-- [end:lwe]


# --8<-- [start:utama]
if __name__ == "__main__":
    print("Periode 7 mod 15   :", faktor_dari_periode(7, 15))
    print("Periode 3 mod 3233 :", faktor_dari_periode(3, 3233))

    privat, publik = kunci_lamport(b"benih contoh")  # benih asli harus acak
    ttd = tanda_lamport(b"bayar 100", privat)
    print("Tanda tangan       :", sum(map(len, ttd)), "byte")
    print("Awal tanda tangan  :", ttd[0].hex()[:32])
    print("Pesan asli         :", periksa_lamport(b"bayar 100", ttd, publik))
    print("Pesan diubah       :", periksa_lamport(b"bayar 999", ttd, publik))
    beda = sum(x != y for x, y in zip(bit_pesan(b"bayar 100"), bit_pesan(b"bayar 999")))
    print("Bocor jika kunci dipakai 2x:", beda, "dari 256 posisi")

    s, pub = kunci_lwe()
    pesan = "HALO"
    bit = [int(c) for byte in pesan.encode() for c in f"{byte:08b}"]
    sandi = [enkripsi_bit(x, pub) for x in bit]
    buka = [dekripsi_bit(c, s) for c in sandi]
    teks = bytes(int("".join(map(str, buka[i:i + 8])), 2) for i in range(0, len(buka), 8))
    print("Bit terenkripsi    :", len(sandi))
    print("Dekripsi LWE       :", teks.decode())
# --8<-- [end:utama]
