from logaritma_diskret import log_baby_giant


# --8<-- [start:serang]
def pecahkan(p: int, g: int, publik_a: int, publik_b: int):
    """Penyadap: cari rahasia Alice, lalu hitung rahasia bersama."""
    a = log_baby_giant(g, publik_a, p)
    return a, pow(publik_b, a, p)
# --8<-- [end:serang]


# --8<-- [start:utama]
if __name__ == "__main__":
    p, g = 10_000_019, 6  # terlalu kecil!
    a, b = 3_141_592, 2_718_281  # rahasia Alice dan Bob

    publik_a, publik_b = pow(g, a, p), pow(g, b, p)
    a_tebakan, kunci = pecahkan(p, g, publik_a, publik_b)

    print("Yang disadap          : A =", publik_a, "B =", publik_b)
    print("Rahasia Alice ditemukan:", a_tebakan)
    print("Kunci menurut penyadap :", kunci)
    print("Kunci asli             :", pow(publik_a, b, p))
# --8<-- [end:utama]
