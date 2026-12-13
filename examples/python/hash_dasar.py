import hashlib

ALGORITMA = ("md5", "sha1", "sha256", "sha512", "sha3_256")


# --8<-- [start:hash]
def sidik(pesan: str, algoritma: str = "sha256") -> str:
    """Hash sebuah teks, hasilnya dalam heksadesimal."""
    return hashlib.new(algoritma, pesan.encode("utf-8")).hexdigest()
# --8<-- [end:hash]


# --8<-- [start:longsor]
def bit_berbeda(a: str, b: str) -> int:
    """Banyaknya bit yang berbeda antara dua digest heksadesimal."""
    return bin(int(a, 16) ^ int(b, 16)).count("1")
# --8<-- [end:longsor]


# --8<-- [start:utama]
if __name__ == "__main__":
    print("1. Panjang keluaran selalu tetap")
    for nama in ALGORITMA:
        hasil = sidik("Halo Dunia!", nama)
        print(f"   {nama:<8}: {len(hasil) * 4:>3} bit  {hasil[:32]}...")

    print("2. Deterministik:", sidik("Halo Dunia!") == sidik("Halo Dunia!"))

    print("3. Efek longsor")
    a, b = sidik("Halo Dunia!"), sidik("Halo Dunia")
    print("  ", a)
    print("  ", b)
    print("   Bit berbeda:", bit_berbeda(a, b), "dari 256")
# --8<-- [end:utama]
