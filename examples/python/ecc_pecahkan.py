from ecc import P256
from ecdsa import angka_hash

n, G = P256.n, P256.g


# --8<-- [start:bsgs]
def baby_giant(Q, bit: int):
    """Cari d < 2^bit dengan Q = dG. Kembalikan (d, jumlah langkah)."""
    m = 1 << (bit // 2)
    tabel, titik = {}, None
    for j in range(m):              # langkah bayi: jG
        tabel[titik] = j
        titik = P256.tambah(titik, G)

    x, y = titik                    # titik = mG
    lompat = (x, -y % P256.p)       # -mG
    titik = Q
    for i in range(m):              # langkah raksasa: Q - imG
        if titik in tabel:
            return i * m + tabel[titik], m + i + 1
        titik = P256.tambah(titik, lompat)
    return None
# --8<-- [end:bsgs]


def tanda_dengan_k(pesan: bytes, d: int, k: int):
    """Sengaja menerima k dari luar, untuk memperagakan kesalahan."""
    r = P256.kali(k, G)[0] % n
    s = pow(k, -1, n) * (angka_hash(pesan) + r * d) % n
    return r, s


# --8<-- [start:privat]
def privat_dari_k(pesan: bytes, tanda, k: int) -> int:
    """Jika k diketahui: d = (sk - z) / r."""
    r, s = tanda
    return (s * k - angka_hash(pesan)) * pow(r, -1, n) % n
# --8<-- [end:privat]


# --8<-- [start:ulang]
def pecahkan_k_ulang(pesan1, tanda1, pesan2, tanda2) -> int:
    """Dua tanda tangan dengan r sama berarti k sama."""
    (r1, s1), (r2, s2) = tanda1, tanda2
    if r1 != r2:
        raise ValueError("k berbeda")
    k = (angka_hash(pesan1) - angka_hash(pesan2)) * pow(s1 - s2, -1, n) % n
    return privat_dari_k(pesan1, tanda1, k)
# --8<-- [end:ulang]


# --8<-- [start:tebak]
def pecahkan_k_lemah(pesan, tanda, batas: int):
    """k diambil dari rentang sempit: coba satu per satu."""
    r, _ = tanda
    titik = None
    for k in range(1, batas):
        titik = P256.tambah(titik, G)   # titik = kG
        if titik[0] % n == r:
            return privat_dari_k(pesan, tanda, k), k
    return None
# --8<-- [end:tebak]


# --8<-- [start:utama]
if __name__ == "__main__":
    print("1. Kunci privat terlalu kecil")
    for bit in (20, 24, 28, 32):
        d = 3 * (1 << (bit - 2)) + 12345
        hasil, langkah = baby_giant(P256.kali(d, G), bit)
        print(f"   {bit} bit: {langkah} langkah, ketemu: {hasil == d}")

    d = 0xC0FFEE0123456789ABCDEF  # kunci privat korban
    Q = P256.kali(d, G)

    print("2. Nilai k dipakai dua kali")
    m1, m2 = b"Bayar Bob 50 ribu", b"Bayar Carol 20 ribu"
    k = 123456789012345678901234567890
    hasil = pecahkan_k_ulang(m1, tanda_dengan_k(m1, d, k),
                             m2, tanda_dengan_k(m2, d, k))
    print("   Kunci privat bocor:", hasil == d and P256.kali(hasil, G) == Q)

    print("3. Nilai k bisa ditebak")
    hasil, k = pecahkan_k_lemah(m1, tanda_dengan_k(m1, d, 7777), 100_000)
    print(f"   k = {k}, kunci privat bocor: {hasil == d}")
# --8<-- [end:utama]
