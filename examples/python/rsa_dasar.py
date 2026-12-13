import secrets

from prima_lanjutan import miller_rabin
from rsa_aritmetika import fpb, invers_modular


# --8<-- [start:prima]
def prima_acak(bit: int) -> int:
    while True:
        # Paksa dua bit teratas (ukuran pas) dan bit terbawah (ganjil)
        n = secrets.randbits(bit) | (0b11 << (bit - 2)) | 1
        if miller_rabin(n):
            return n
# --8<-- [end:prima]


# --8<-- [start:kunci]
def buat_kunci(bit: int = 2048, e: int = 65537):
    """Kembalikan kunci publik (e, n) dan kunci privat (d, n)."""
    while True:
        p, q = prima_acak(bit // 2), prima_acak(bit // 2)
        phi = (p - 1) * (q - 1)
        if p != q and fpb(e, phi) == 1:
            break

    n = p * q
    return (e, n), (invers_modular(e, phi), n)
# --8<-- [end:kunci]


# --8<-- [start:enkripsi]
def enkripsi(pesan: bytes, publik) -> int:
    e, n = publik
    m = int.from_bytes(pesan, "big")
    if m >= n:
        raise ValueError("Pesan terlalu panjang untuk kunci ini")
    return pow(m, e, n)


def dekripsi(c: int, privat) -> bytes:
    d, n = privat
    m = pow(c, d, n)
    return m.to_bytes((m.bit_length() + 7) // 8, "big")
# --8<-- [end:enkripsi]


# --8<-- [start:utama]
if __name__ == "__main__":
    # Contoh kecil yang bisa dihitung ulang dengan tangan
    publik, privat = (17, 2773), (157, 2773)
    c = enkripsi(b"H", publik)
    print("Kecil: 'H' =", ord("H"), "-> c =", c, "->", dekripsi(c, privat).decode())

    publik, privat = buat_kunci(2048)
    pesan = b"Rapat pukul tujuh di ruang biasa"
    c = enkripsi(pesan, publik)
    print("Panjang n (bit):", publik[1].bit_length())
    print("Hasil dekripsi :", dekripsi(c, privat).decode())
    print("Deterministik  :", enkripsi(pesan, publik) == c)
# --8<-- [end:utama]
