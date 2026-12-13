import hashlib


# --8<-- [start:hash]
def daun(data: str) -> bytes:
    return hashlib.sha256(b"\x00" + data.encode()).digest()


def gabung(kiri: bytes, kanan: bytes) -> bytes:
    return hashlib.sha256(b"\x01" + kiri + kanan).digest()  # awalan beda
# --8<-- [end:hash]


# --8<-- [start:pohon]
def bangun(data: list[str]) -> list[list[bytes]]:
    """Semua tingkat pohon, dari daun sampai akar."""
    tingkat = [[daun(d) for d in data]]
    while len(tingkat[-1]) > 1:
        bawah = tingkat[-1]
        atas = [gabung(bawah[i], bawah[i + 1]) for i in range(0, len(bawah) - 1, 2)]
        if len(bawah) % 2:  # yang tanpa pasangan naik apa adanya
            atas.append(bawah[-1])
        tingkat.append(atas)
    return tingkat
# --8<-- [end:pohon]


# --8<-- [start:bukti]
def bukti(tingkat, indeks: int):
    """Hash saudara di sepanjang jalan menuju akar."""
    jalur = []
    for baris in tingkat[:-1]:
        saudara = indeks ^ 1
        if saudara < len(baris):
            jalur.append((saudara < indeks, baris[saudara]))  # (di kiri?, hash)
        indeks //= 2
    return jalur


def periksa(data: str, jalur, akar: bytes) -> bool:
    h = daun(data)
    for di_kiri, saudara in jalur:
        h = gabung(saudara, h) if di_kiri else gabung(h, saudara)
    return h == akar
# --8<-- [end:bukti]


# --8<-- [start:utama]
if __name__ == "__main__":
    data = ["Ani->Budi:5", "Budi->Cici:2", "Cici->Dedi:1", "Dedi->Ani:4", "Eka->Ani:3"]
    pohon = bangun(data)
    akar = pohon[-1][0]
    for i, baris in enumerate(pohon):
        print("Tingkat", i, ":", " ".join(h.hex()[:6] for h in baris))

    jalur = bukti(pohon, 2)
    print("Panjang bukti :", len(jalur))
    print("Data asli     :", periksa(data[2], jalur, akar))
    print("Data diubah   :", periksa("Cici->Dedi:100", jalur, akar))

    besar = bangun([f"data-{i}" for i in range(1_000_000)])
    print("Sejuta data, panjang bukti:", len(bukti(besar, 123456)))
# --8<-- [end:utama]
