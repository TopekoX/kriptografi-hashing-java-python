from math import gcd, isqrt

from prima_lanjutan import miller_rabin


def prima_berikutnya(n: int) -> int:
    n += 1
    while not miller_rabin(n):
        n += 1
    return n


# --8<-- [start:rho]
def pollard_rho(n: int):
    """Kembalikan (faktor, jumlah langkah). Untuk n ganjil dan komposit."""
    c = 1
    while True:
        x = y = 2
        d, langkah = 1, 0
        while d == 1:
            x = (x * x + c) % n          # maju satu langkah
            y = (y * y + c) % n          # maju dua langkah
            y = (y * y + c) % n
            d = gcd(abs(x - y), n)
            langkah += 1
        if d != n:
            return d, langkah
        c += 1                           # gagal, coba deret lain
# --8<-- [end:rho]


# --8<-- [start:fermat]
def faktor_fermat(n: int, batas: int = 1_000_000):
    """Cari a, b dengan n = a^2 - b^2. Cepat jika p dan q berdekatan."""
    a = isqrt(n)
    if a * a < n:
        a += 1
    for langkah in range(1, batas + 1):
        b = isqrt(a * a - n)
        if b * b == a * a - n:
            return a - b, a + b, langkah
        a += 1
    return None
# --8<-- [end:fermat]


# --8<-- [start:privat]
def kunci_privat(p: int, q: int, e: int) -> int:
    """Begitu p dan q diketahui, d langsung bisa dihitung."""
    return pow(e, -1, (p - 1) * (q - 1))
# --8<-- [end:privat]


# --8<-- [start:akar]
def akar_pangkat_tiga(c: int) -> int:
    rendah, tinggi = 0, 1 << (c.bit_length() // 3 + 1)
    while rendah < tinggi:
        tengah = (rendah + tinggi) // 2
        if tengah ** 3 < c:
            rendah = tengah + 1
        else:
            tinggi = tengah
    return rendah
# --8<-- [end:akar]


# --8<-- [start:utama]
if __name__ == "__main__":
    e = 65537

    print("1. Pollard rho: makin besar prima, makin banyak langkah")
    for bit in (16, 24, 32, 40):
        p = prima_berikutnya(3 << (bit - 2))
        q = prima_berikutnya(7 << (bit - 3))
        faktor, langkah = pollard_rho(p * q)
        print(f"   prima {bit} bit : {langkah} langkah, benar: {faktor in (p, q)}")

    print("2. Memecahkan pesan dengan memfaktorkan n")
    p, q = prima_berikutnya(3 << 30), prima_berikutnya(7 << 29)
    n = p * q
    c = pow(int.from_bytes(b"AMAN?", "big"), e, n)  # yang disadap
    faktor, _ = pollard_rho(n)
    m = pow(c, kunci_privat(faktor, n // faktor, e), n)
    print("   Pesan  :", m.to_bytes(5, "big").decode())

    print("3. Prima berdekatan, n 2048 bit")
    p = prima_berikutnya(3 << 1022)
    q = prima_berikutnya(p + 10**6)
    a, b, langkah = faktor_fermat(p * q)
    print("   Fermat :", (a, b) == (p, q), "dalam", langkah, "langkah")

    print("4. Dua kunci memakai prima yang sama")
    bersama = prima_berikutnya(3 << 1022)
    n1 = bersama * prima_berikutnya(5 << 1021)
    n2 = bersama * prima_berikutnya(7 << 1021)
    print("   FPB(n1, n2) adalah faktornya:", gcd(n1, n2) == bersama)

    print("5. e = 3 tanpa padding")
    p, q = prima_berikutnya(3 << 1022), prima_berikutnya(7 << 1021)
    c = pow(int.from_bytes(b"PIN: 4821", "big"), 3, p * q)
    print("   Pesan  :", akar_pangkat_tiga(c).to_bytes(9, "big").decode())
# --8<-- [end:utama]
