import hashlib


# --8<-- [start:potong]
def potongan(pesan: str, bit: int) -> int:
    """SHA-256 yang hanya diambil `bit` bit pertamanya."""
    penuh = hashlib.sha256(pesan.encode()).digest()
    return int.from_bytes(penuh, "big") >> (256 - bit)
# --8<-- [end:potong]


# --8<-- [start:tabrakan]
def cari_tabrakan(bit: int):
    """Cari DUA pesan apa saja dengan hash sama (serangan ulang tahun)."""
    pernah = {}
    i = 0
    while True:
        pesan = f"pesan-{i}"
        nilai = potongan(pesan, bit)
        if nilai in pernah:
            return pernah[nilai], pesan, i + 1
        pernah[nilai] = pesan
        i += 1
# --8<-- [end:tabrakan]


# --8<-- [start:kedua]
def cari_pesan_kedua(asli: str, bit: int):
    """Cari pesan lain yang hash-nya sama dengan pesan TERTENTU."""
    target = potongan(asli, bit)
    i = 0
    while True:
        pesan = f"pesan-{i}"
        if pesan != asli and potongan(pesan, bit) == target:
            return pesan, i + 1
        i += 1
# --8<-- [end:kedua]


# --8<-- [start:peluang]
def peluang_sama(orang: int, hari: int = 365) -> float:
    tidak_sama = 1.0
    for i in range(orang):
        tidak_sama *= (hari - i) / hari
    return 1 - tidak_sama
# --8<-- [end:peluang]


# --8<-- [start:utama]
if __name__ == "__main__":
    print("1. Paradoks ulang tahun")
    for orang in (10, 23, 50, 70):
        print(f"   {orang} orang: {peluang_sama(orang) * 100:.1f}%")

    print("2. Tabrakan (dua pesan bebas)")
    for bit in (16, 24, 32, 40):
        a, b, coba = cari_tabrakan(bit)
        print(f"   {bit} bit: {coba} percobaan  ({a} = {b})")

    print("3. Pesan kedua (satu pesan sudah ditentukan)")
    for bit in (12, 16, 20):
        pesan, coba = cari_pesan_kedua("Saya berutang 50 ribu", bit)
        print(f"   {bit} bit: {coba} percobaan  ({pesan})")
# --8<-- [end:utama]
