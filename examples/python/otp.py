import secrets

# --8<-- [start:alfabet]
# Spasi di indeks 0, lalu A sampai Z
ALFABET = " ABCDEFGHIJKLMNOPQRSTUVWXYZ"
# --8<-- [end:alfabet]


# --8<-- [start:kunci]
def buat_kunci(panjang: int) -> list[int]:
    # Satu bilangan acak (0..26) untuk setiap karakter pesan
    return [secrets.randbelow(len(ALFABET)) for _ in range(panjang)]
# --8<-- [end:kunci]


# --8<-- [start:sandi]
def _geser(teks: str, kunci: list[int], arah: int) -> str:
    if len(kunci) != len(teks):
        raise ValueError("Panjang kunci harus sama dengan panjang pesan")

    hasil = ""
    for huruf, angka in zip(teks.upper(), kunci):
        indeks = ALFABET.find(huruf)

        if indeks == -1:
            raise ValueError(f"Karakter di luar alfabet: {huruf!r}")

        hasil += ALFABET[(indeks + arah * angka) % len(ALFABET)]

    return hasil


def enkripsi(plaintext: str, kunci: list[int]) -> str:
    return _geser(plaintext, kunci, +1)


def dekripsi(ciphertext: str, kunci: list[int]) -> str:
    return _geser(ciphertext, kunci, -1)
# --8<-- [end:sandi]


# --8<-- [start:utama]
if __name__ == "__main__":
    pesan = "KRIPTOGRAFI PENTING UNTUK MATA UANG KRIPTO"
    kunci = buat_kunci(len(pesan))

    sandi = enkripsi(pesan, kunci)

    print("Plaintext :", pesan)
    print("Kunci     :", kunci[:12], "...")
    print("Ciphertext:", sandi)
    print("Dekripsi  :", dekripsi(sandi, kunci))
# --8<-- [end:utama]
