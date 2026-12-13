import hashlib
import secrets

from ecc import P256
from ecdh import buat_kunci


# --8<-- [start:tanda]
def angka_hash(pesan: bytes) -> int:
    return int.from_bytes(hashlib.sha256(pesan).digest(), "big")


def tanda_tangani(pesan: bytes, d: int, kurva=P256):
    n, z = kurva.n, angka_hash(pesan)
    while True:
        k = 1 + secrets.randbelow(n - 1)  # baru untuk SETIAP tanda tangan
        r = kurva.kali(k, kurva.g)[0] % n
        s = pow(k, -1, n) * (z + r * d) % n
        if r and s:
            return r, s
# --8<-- [end:tanda]


# --8<-- [start:periksa]
def periksa(pesan: bytes, tanda, Q, kurva=P256) -> bool:
    n, (r, s) = kurva.n, tanda
    if not (1 <= r < n and 1 <= s < n) or Q is None or not kurva.ada(Q):
        return False

    w = pow(s, -1, n)
    u1 = angka_hash(pesan) * w % n
    u2 = r * w % n
    titik = kurva.tambah(kurva.kali(u1, kurva.g), kurva.kali(u2, Q))
    return titik is not None and titik[0] % n == r
# --8<-- [end:periksa]


# --8<-- [start:utama]
if __name__ == "__main__":
    d, Q = buat_kunci(P256)
    pesan = b"Alice membayar Bob 50 ribu"
    tanda = tanda_tangani(pesan, d)

    print("Pesan asli          :", periksa(pesan, tanda, Q))
    print("Pesan diubah        :", periksa(b"Alice membayar Bob 500 ribu", tanda, Q))
    print("Kunci publik lain   :", periksa(pesan, tanda, buat_kunci(P256)[1]))
    print("Tanda tangan ulang sama:", tanda_tangani(pesan, d) == tanda)
# --8<-- [end:utama]
