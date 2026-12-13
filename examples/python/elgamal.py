import secrets

from dh_parameter import G, P


# --8<-- [start:dasar]
def buat_kunci(p: int, g: int):
    x = secrets.randbelow(p - 3) + 2  # kunci privat
    return x, pow(g, x, p)            # (privat, publik h)


def enkripsi(m: int, p: int, g: int, h: int, k: int = None):
    if k is None:
        k = secrets.randbelow(p - 3) + 2  # harus baru untuk SETIAP pesan
    return pow(g, k, p), m * pow(h, k, p) % p


def dekripsi(c1: int, c2: int, p: int, x: int) -> int:
    # c1^(p-1-x) sama dengan invers dari c1^x
    return c2 * pow(c1, p - 1 - x, p) % p
# --8<-- [end:dasar]


# --8<-- [start:k_ulang]
def tebak_dari_k_sama(c2_a: int, m_a: int, c2_b: int, p: int) -> int:
    """Jika k dipakai dua kali, satu pesan yang diketahui membuka yang lain."""
    return c2_b * m_a * pow(c2_a, -1, p) % p
# --8<-- [end:k_ulang]


# --8<-- [start:utama]
if __name__ == "__main__":
    p, g, x, k = 467, 2, 127, 213
    h = pow(g, x, p)
    c1, c2 = enkripsi(100, p, g, h, k)
    print("Kunci publik h :", h)
    print("Ciphertext     :", c1, c2)
    print("Dekripsi       :", dekripsi(c1, c2, p, x))
    print("c2 dikali 2    :", dekripsi(c1, c2 * 2 % p, p, x))
    _, c2_b = enkripsi(331, p, g, h, k)  # kesalahan: k sama
    print("Pesan kedua    :", tebak_dari_k_sama(c2, 100, c2_b, p))

    x, h = buat_kunci(P, G)
    m = int.from_bytes(b"Rapat pukul tujuh", "big")
    a, b = enkripsi(m, P, G, h), enkripsi(m, P, G, h)
    buka = dekripsi(*a, P, x)
    print("Panjang prima  :", P.bit_length(), "bit")
    print("Dekripsi       :", buka.to_bytes((buka.bit_length() + 7) // 8, "big").decode())
    print("Dua ciphertext sama?", a == b)
# --8<-- [end:utama]
