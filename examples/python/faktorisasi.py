# --8<-- [start:faktor]
def faktor_prima(n: int) -> list[int]:
    faktor = []
    pembagi = 2

    while pembagi * pembagi <= n:
        while n % pembagi == 0:  # ambil faktor yang sama sampai habis
            faktor.append(pembagi)
            n //= pembagi
        pembagi += 1

    if n > 1:
        faktor.append(n)  # sisanya pasti prima

    return faktor
# --8<-- [end:faktor]


# --8<-- [start:utama]
if __name__ == "__main__":
    for n in (210, 360, 6943, 1_000_000, 100_000_980_001_501):
        print(n, "=", " x ".join(map(str, faktor_prima(n))))
# --8<-- [end:utama]
