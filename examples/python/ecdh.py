import hashlib
import secrets

from ecc import KECIL, P256


# --8<-- [start:ecdh]
def buat_kunci(kurva):
    d = 1 + secrets.randbelow(kurva.n - 1)  # privat: 1 .. n-1
    return d, kurva.kali(d, kurva.g)        # publik: titik dG


def rahasia_bersama(kurva, privat: int, publik_lawan) -> bytes:
    # Titik dari luar WAJIB diperiksa
    if publik_lawan is None or not kurva.ada(publik_lawan):
        raise ValueError("Kunci publik tidak sah")
    x, _ = kurva.kali(privat, publik_lawan)
    ukuran = (kurva.p.bit_length() + 7) // 8
    return hashlib.sha256(x.to_bytes(ukuran, "big")).digest()
# --8<-- [end:ecdh]


# --8<-- [start:utama]
if __name__ == "__main__":
    a, b = 3, 9
    A, B = KECIL.kali(a, KECIL.g), KECIL.kali(b, KECIL.g)
    print("Kurva kecil: A =", A, " B =", B)
    print("  Alice:", KECIL.kali(a, B), "  Bob:", KECIL.kali(b, A))

    a, A = buat_kunci(P256)
    b, B = buat_kunci(P256)
    kunci_a = rahasia_bersama(P256, a, B)
    kunci_b = rahasia_bersama(P256, b, A)
    print("P-256: kunci sama  :", kunci_a == kunci_b)
    print("P-256: panjang     :", len(kunci_a), "byte")

    try:
        rahasia_bersama(P256, a, (1, 1))
    except ValueError as galat:
        print("Titik palsu (1, 1) :", galat)
# --8<-- [end:utama]
