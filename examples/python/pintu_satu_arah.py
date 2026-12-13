import time


# --8<-- [start:kunci]
def jumlah_kunci_simetris(n: int) -> int:
    return n * (n - 1) // 2  # satu kunci untuk setiap pasangan


def jumlah_kunci_asimetris(n: int) -> int:
    return 2 * n  # satu pasang kunci per orang
# --8<-- [end:kunci]


# --8<-- [start:faktor]
def faktorkan(n: int) -> tuple[int, int, int]:
    """Cari faktor terkecil n. Hasil: (p, q, banyak percobaan)."""
    percobaan = 0
    d = 2

    while d * d <= n:
        percobaan += 1
        if n % d == 0:
            return d, n // d, percobaan
        d += 1

    return 1, n, percobaan  # n bilangan prima
# --8<-- [end:faktor]


# --8<-- [start:utama]
if __name__ == "__main__":
    for n in (10, 1_000, 1_000_000):
        print(f"{n:>9} orang | simetris {jumlah_kunci_simetris(n):>12}"
              f" | asimetris {jumlah_kunci_asimetris(n):>8}")

    print()
    for p, q in ((53, 131), (1_009, 1_013), (100_003, 100_019),
                 (10_000_019, 10_000_079)):
        n = p * q  # arah mudah: satu perkalian

        mulai = time.perf_counter()
        a, b, percobaan = faktorkan(n)  # arah sulit
        lama = time.perf_counter() - mulai

        print(f"{n} = {a} x {b} | percobaan: {percobaan}")
        print(f"  waktu: {lama:.4f} detik")
# --8<-- [end:utama]
