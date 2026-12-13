from math import isqrt


# --8<-- [start:naif]
def prima(n: int) -> bool:
    if n < 2:
        return False
    if n < 4:  # 2 dan 3
        return True
    if n % 2 == 0:
        return False

    # Cukup coba pembagi ganjil sampai akar n (termasuk akarnya)
    for pembagi in range(3, isqrt(n) + 1, 2):
        if n % pembagi == 0:
            return False

    return True
# --8<-- [end:naif]


# --8<-- [start:utama]
if __name__ == "__main__":
    print("Prima sampai 50:", [n for n in range(51) if prima(n)])

    for n in (25, 97, 6943, 2**31 - 1):
        print(n, "prima" if prima(n) else "komposit")
# --8<-- [end:utama]
