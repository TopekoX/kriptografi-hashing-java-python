import hashlib
import secrets

from rsa_dasar import buat_kunci

GARAM = 32  # panjang salt = panjang SHA-256


# --8<-- [start:pss]
def mgf1(benih: bytes, panjang: int) -> bytes:
    """Perpanjang benih menjadi deretan byte sepanjang yang diminta."""
    hasil, i = b"", 0
    while len(hasil) < panjang:
        hasil += hashlib.sha256(benih + i.to_bytes(4, "big")).digest()
        i += 1
    return hasil[:panjang]


def xor(a: bytes, b: bytes) -> bytes:
    return bytes(x ^ y for x, y in zip(a, b))


def hash_bergaram(pesan: bytes, salt: bytes) -> bytes:
    return hashlib.sha256(bytes(8) + hashlib.sha256(pesan).digest() + salt).digest()


def tanda_tangani(pesan: bytes, privat) -> bytes:
    d, n = privat
    bit = n.bit_length() - 1
    panjang = (bit + 7) // 8

    salt = secrets.token_bytes(GARAM)
    h = hash_bergaram(pesan, salt)
    db = bytes(panjang - GARAM - len(h) - 2) + b"\x01" + salt
    tersamar = bytearray(xor(db, mgf1(h, len(db))))
    tersamar[0] &= 0xFF >> (8 * panjang - bit)  # agar nilainya < n
    em = bytes(tersamar) + h + b"\xbc"

    s = pow(int.from_bytes(em, "big"), d, n)
    return s.to_bytes((n.bit_length() + 7) // 8, "big")
# --8<-- [end:pss]


# --8<-- [start:verifikasi]
def verifikasi(pesan: bytes, ttd: bytes, publik) -> bool:
    e, n = publik
    bit = n.bit_length() - 1
    panjang = (bit + 7) // 8
    s = int.from_bytes(ttd, "big")
    if len(ttd) != (n.bit_length() + 7) // 8 or s >= n:
        return False

    m = pow(s, e, n)
    if m.bit_length() > bit:
        return False
    em = m.to_bytes(panjang, "big")
    tersamar, h = em[:-33], em[-33:-1]
    if em[-1] != 0xBC:
        return False

    db = bytearray(xor(tersamar, mgf1(h, len(tersamar))))
    db[0] &= 0xFF >> (8 * panjang - bit)
    nol = len(db) - GARAM - 1
    if bytes(db[:nol]) != bytes(nol) or db[nol] != 1:
        return False
    return hash_bergaram(pesan, bytes(db[nol + 1:])) == h
# --8<-- [end:verifikasi]


# --8<-- [start:polos]
def tanda_polos(m: int, d: int, n: int) -> int:
    return pow(m, d, n)  # JANGAN dipakai sungguhan


def periksa_polos(m: int, s: int, e: int, n: int) -> bool:
    return pow(s, e, n) == m


def demo_pemalsuan() -> None:
    e, d, n = 17, 157, 2773
    s5, s7 = tanda_polos(5, d, n), tanda_polos(7, d, n)
    palsu = s5 * s7 % n  # tanpa kunci privat
    print("Tanda tangan 5 dan 7     :", s5, s7)
    print("Palsu untuk 35 diterima  :", periksa_polos(35, palsu, e, n))
    s = 1234  # pilih tanda tangan dulu, baru hitung "pesannya"
    m = pow(s, e, n)
    print("Pasangan karangan        :", m, s, periksa_polos(m, s, e, n))
# --8<-- [end:polos]


# --8<-- [start:utama]
if __name__ == "__main__":
    demo_pemalsuan()

    publik, privat = buat_kunci(2048)
    pesan = b"KIRIM UANG 100 RIBU KE REKENING BUDI"
    ttd = tanda_tangani(pesan, privat)
    lain, _ = buat_kunci(2048)

    print("Panjang tanda tangan     :", len(ttd), "byte")
    print("Pesan asli               :", verifikasi(pesan, ttd, publik))
    print("Pesan diubah             :",
          verifikasi(pesan.replace(b"100", b"999"), ttd, publik))
    print("Kunci publik lain        :", verifikasi(pesan, ttd, lain))
    print("Tanda tangan dua kali sama:", tanda_tangani(pesan, privat) == ttd)
# --8<-- [end:utama]
