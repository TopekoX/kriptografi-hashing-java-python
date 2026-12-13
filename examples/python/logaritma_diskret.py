from math import isqrt


# --8<-- [start:pangkat]
def pangkat_mod(basis: int, pangkat: int, m: int) -> int:
    """basis^pangkat mod m dengan cara kuadratkan-dan-kalikan."""
    hasil = 1
    basis %= m

    while pangkat > 0:
        if pangkat & 1:  # bit terakhir 1
            hasil = hasil * basis % m
        basis = basis * basis % m
        pangkat >>= 1

    return hasil
# --8<-- [end:pangkat]


# --8<-- [start:brute]
def log_brute_force(b: int, a: int, m: int):
    """Cari c terkecil dengan b^c mod m = a."""
    nilai = 1
    for c in range(m):
        if nilai == a:
            return c
        nilai = nilai * b % m
    return None
# --8<-- [end:brute]


# --8<-- [start:bsgs]
def log_baby_giant(b: int, a: int, m: int):
    """Baby-step giant-step, untuk modulus prima. Sekitar akar m langkah."""
    n = isqrt(m) + 1

    tabel = {}  # baby step: b^j -> j
    nilai = 1
    for j in range(n):
        tabel.setdefault(nilai, j)
        nilai = nilai * b % m

    loncat = pow(b, -n, m)  # b^(-n) mod m
    y = a
    for i in range(n):  # giant step
        if y in tabel:
            return i * n + tabel[y]
        y = y * loncat % m

    return None
# --8<-- [end:bsgs]


# --8<-- [start:utama]
if __name__ == "__main__":
    b, m, rahasia = 6, 10_000_019, 7_654_321

    a = pangkat_mod(b, rahasia, m)
    print(f"{b}^{rahasia} mod {m} = {a}")

    for cari in (log_brute_force, log_baby_giant):
        c = cari(b, a, m)
        print(f"{cari.__name__}: c = {c}, cocok = {pangkat_mod(b, c, m) == a}")
# --8<-- [end:utama]
