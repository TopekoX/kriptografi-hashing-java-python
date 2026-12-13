# --8<-- [start:kurva]
class Kurva:
    """y^2 = x^3 + ax + b (mod p). Titik tak hingga O ditulis None."""

    def __init__(self, p, a, b, g, n):
        self.p, self.a, self.b = p, a, b
        self.g, self.n = g, n  # titik generator dan ordenya

    def ada(self, titik) -> bool:
        if titik is None:
            return True
        x, y = titik
        return (y * y - (x**3 + self.a * x + self.b)) % self.p == 0
# --8<-- [end:kurva]

# --8<-- [start:tambah]
    def tambah(self, P, Q):
        if P is None:
            return Q
        if Q is None:
            return P

        (x1, y1), (x2, y2), p = P, Q, self.p
        if x1 == x2 and (y1 + y2) % p == 0:
            return None  # P + (-P) = O

        if P == Q:  # kemiringan garis singgung
            m = (3 * x1 * x1 + self.a) * pow(2 * y1, -1, p)
        else:       # kemiringan garis lewat P dan Q
            m = (y2 - y1) * pow(x2 - x1, -1, p)

        x3 = (m * m - x1 - x2) % p
        return x3, (m * (x1 - x3) - y1) % p
# --8<-- [end:tambah]

# --8<-- [start:kali]
    def kali(self, k: int, P):
        """Double-and-add: hitung kP, membaca bit k dari kiri."""
        hasil = None
        for bit in bin(k)[2:]:
            hasil = self.tambah(hasil, hasil)  # gandakan
            if bit == "1":
                hasil = self.tambah(hasil, P)  # tambahkan P
        return hasil
# --8<-- [end:kali]


# --8<-- [start:daftar]
# Kurva mainan untuk belajar
KECIL = Kurva(p=17, a=2, b=2, g=(5, 1), n=19)

# Kurva standar NIST P-256
P256 = Kurva(
    p=2**256 - 2**224 + 2**192 + 2**96 - 1,
    a=-3,
    b=0x5AC635D8AA3A93E7B3EBBD55769886BC651D06B0CC53B0F63BCE3C3E27D2604B,
    g=(0x6B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C296,
       0x4FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5),
    n=0xFFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC632551,
)
# --8<-- [end:daftar]


# --8<-- [start:utama]
if __name__ == "__main__":
    for k in range(1, 20):
        titik = KECIL.kali(k, KECIL.g)
        print(f"{k:2}G = {titik if titik else 'O'}")

    print("P-256: G pada kurva :", P256.ada(P256.g))
    print("P-256: nG = O       :", P256.kali(P256.n, P256.g) is None)
# --8<-- [end:utama]
