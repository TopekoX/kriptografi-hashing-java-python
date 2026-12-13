# --8<-- [start:fpb]
def fpb(a: int, b: int) -> int:
    """Algoritma Euclidean, versi rekursif."""
    if b == 0:
        return a
    return fpb(b, a % b)


def fpb_iteratif(a: int, b: int) -> int:
    while b != 0:
        a, b = b, a % b
    return a
# --8<-- [end:fpb]


# --8<-- [start:brute]
def invers_brute(a: int, m: int):
    """Coba semua kandidat. Hanya layak untuk m kecil."""
    for x in range(1, m):
        if a * x % m == 1:
            return x
    return None
# --8<-- [end:brute]


# --8<-- [start:diperluas]
def fpb_diperluas(a: int, b: int):
    """Kembalikan (g, x, y) sehingga a*x + b*y = g = FPB(a, b)."""
    if b == 0:
        return a, 1, 0

    g, x1, y1 = fpb_diperluas(b, a % b)
    return g, y1, x1 - (a // b) * y1


def invers_modular(a: int, m: int):
    g, x, _ = fpb_diperluas(a % m, m)
    return x % m if g == 1 else None
# --8<-- [end:diperluas]


# --8<-- [start:utama]
if __name__ == "__main__":
    print("FPB(1071, 462) =", fpb(1071, 462), fpb_iteratif(1071, 462))
    print("Invers 17 mod 2668 (brute)     :", invers_brute(17, 2668))
    print("Invers 17 mod 2668 (diperluas) :", invers_modular(17, 2668))
    print("Invers 6 mod 15                :", invers_modular(6, 15))
    print("fpb_diperluas(17, 2668)        :", fpb_diperluas(17, 2668))
# --8<-- [end:utama]
