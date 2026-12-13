import secrets


# --8<-- [start:inti]
def kunci_rahasia(p: int) -> int:
    return 2 + secrets.randbelow(p - 3)  # rentang 2 .. p-2


def kunci_publik(g: int, rahasia: int, p: int) -> int:
    return pow(g, rahasia, p)


def rahasia_bersama(publik_lawan: int, rahasia: int, p: int) -> int:
    return pow(publik_lawan, rahasia, p)
# --8<-- [end:inti]


# --8<-- [start:primitif]
def faktor_unik(n: int) -> set[int]:
    faktor, d = set(), 2
    while d * d <= n:
        while n % d == 0:
            faktor.add(d)
            n //= d
        d += 1
    if n > 1:
        faktor.add(n)
    return faktor


def akar_primitif(g: int, p: int) -> bool:
    """g akar primitif dari prima p jika g^((p-1)/q) != 1 untuk tiap faktor q."""
    return all(pow(g, (p - 1) // q, p) != 1 for q in faktor_unik(p - 1))
# --8<-- [end:primitif]


# --8<-- [start:utama]
if __name__ == "__main__":
    p, g = 23, 5  # diketahui semua orang

    a, b = 6, 15  # rahasia Alice dan Bob (dibuat tetap agar mudah dicek)
    A = kunci_publik(g, a, p)
    B = kunci_publik(g, b, p)

    print("Alice mengirim A =", A)
    print("Bob mengirim B   =", B)
    print("Alice menghitung :", rahasia_bersama(B, a, p))
    print("Bob menghitung   :", rahasia_bersama(A, b, p))

    print("Akar primitif 23 :", [x for x in range(2, 23) if akar_primitif(x, 23)])
# --8<-- [end:utama]
