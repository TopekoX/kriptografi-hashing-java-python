import hashlib
from itertools import product

KAMUS = ["123456", "password", "qwerty", "rahasia", "bismillah", "indonesia"]
JUMLAH_RANTAI, PANJANG = 600, 50


def sha(teks: str) -> str:
    return hashlib.sha256(teks.encode()).hexdigest()


# --8<-- [start:brute]
def brute_force(sasaran: str, panjang: int):
    """Coba semua kata huruf kecil dengan panjang tertentu."""
    for n, huruf in enumerate(product("abcdefghijklmnopqrstuvwxyz", repeat=panjang), 1):
        kata = "".join(huruf)
        if sha(kata) == sasaran:
            return f"{kata}, percobaan ke-{n}"
    return None
# --8<-- [end:brute]


# --8<-- [start:kamus]
def serangan_kamus(sasaran: str, salt: str = ""):
    for kata in KAMUS:
        for calon in (kata, kata.capitalize(), kata + "123"):
            if sha(salt + calon) == sasaran:
                return calon
    return None
# --8<-- [end:kamus]


# --8<-- [start:pelangi]
def reduksi(h: str, i: int) -> str:
    """Ubah hash kembali menjadi PIN 4 digit (BUKAN membalik hash)."""
    return f"{(int(h[:12], 16) + i) % 10000:04d}"


def buat_tabel() -> dict:
    tabel = {}
    for k in range(JUMLAH_RANTAI):
        awal = f"{k * 16 % 10000:04d}"
        x = awal
        for i in range(PANJANG):
            x = reduksi(sha(x), i)
        tabel.setdefault(x, []).append(awal)  # simpan ujung dan awal saja
    return tabel


def cari(tabel: dict, sasaran: str):
    for mulai in range(PANJANG - 1, -1, -1):  # tebak posisinya di rantai
        h = sasaran
        for i in range(mulai, PANJANG):
            x = reduksi(h, i)
            h = sha(x)
        for awal in tabel.get(x, []):  # telusuri rantai dari awal
            y = awal
            for i in range(PANJANG):
                if sha(y) == sasaran:
                    return y
                y = reduksi(sha(y), i)
    return None
# --8<-- [end:pelangi]


# --8<-- [start:utama]
if __name__ == "__main__":
    print("Brute force :", brute_force(sha("kopi"), 4))
    print("Kamus       :", serangan_kamus(sha("Rahasia")))
    print("Dengan salt :", serangan_kamus(sha("x7Qp" + "Rahasia")))
    print("Salt bocor  :", serangan_kamus(sha("x7Qp" + "Rahasia"), "x7Qp"))

    tabel = buat_tabel()
    print("Rantai      :", JUMLAH_RANTAI, "rantai, ujung berbeda:", len(tabel))
    for pin in ("0042", "1234", "8080"):
        print("Tabel       :", pin, "->", cari(tabel, sha(pin)))
    berhasil = sum(cari(tabel, sha(f"{n:04d}")) is not None for n in range(0, 10000, 50))
    print("Cakupan     :", berhasil, "dari 200 contoh")
# --8<-- [end:utama]
