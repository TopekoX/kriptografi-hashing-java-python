import secrets


# --8<-- [start:fermat]
def lolos_fermat(n: int, a: int) -> bool:
    return pow(a, n - 1, n) == 1


def fermat(n: int, ulang: int = 20) -> bool:
    """False: pasti komposit. True: MUNGKIN prima."""
    if n < 4:
        return n in (2, 3)

    return all(lolos_fermat(n, 2 + secrets.randbelow(n - 3))
               for _ in range(ulang))
# --8<-- [end:fermat]


# --8<-- [start:millerrabin]
def lolos_miller_rabin(n: int, a: int) -> bool:
    # Tulis n - 1 = 2^s * d dengan d ganjil
    d, s = n - 1, 0
    while d % 2 == 0:
        d //= 2
        s += 1

    x = pow(a, d, n)
    if x in (1, n - 1):
        return True

    for _ in range(s - 1):
        x = x * x % n
        if x == n - 1:
            return True

    return False


def miller_rabin(n: int, ulang: int = 40) -> bool:
    if n < 4:
        return n in (2, 3)
    if n % 2 == 0:
        return False

    return all(lolos_miller_rabin(n, 2 + secrets.randbelow(n - 3))
               for _ in range(ulang))
# --8<-- [end:millerrabin]


# --8<-- [start:utama]
if __name__ == "__main__":
    # 561 = 3 x 11 x 17 adalah bilangan Carmichael
    basis = range(2, 560)
    print("Basis yang tertipu pada 561, dari", len(basis))
    print("  Fermat      :", sum(lolos_fermat(561, a) for a in basis))
    print("  Miller-Rabin:", sum(lolos_miller_rabin(561, a) for a in basis))

    for n in (2**89 - 1, 2**107 - 1, (2**61 - 1) * (2**89 - 1)):
        print(n, "->", "mungkin prima" if miller_rabin(n) else "komposit")
# --8<-- [end:utama]
