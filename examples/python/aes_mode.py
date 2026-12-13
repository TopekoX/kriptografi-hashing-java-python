import secrets

from aes import dekripsi_blok, enkripsi_blok

UKURAN_BLOK = 16


# --8<-- [start:padding]
def tambah_padding(data: bytes) -> bytes:
    """PKCS#7: tambahkan n byte bernilai n (1 sampai 16)."""
    n = UKURAN_BLOK - len(data) % UKURAN_BLOK
    return data + bytes([n]) * n


def buang_padding(data: bytes) -> bytes:
    n = data[-1]
    if not 1 <= n <= UKURAN_BLOK or data[-n:] != bytes([n]) * n:
        raise ValueError("Padding tidak sah")
    return data[:-n]
# --8<-- [end:padding]


def potong(data: bytes) -> list[bytes]:
    return [data[i:i + UKURAN_BLOK] for i in range(0, len(data), UKURAN_BLOK)]


# --8<-- [start:mode]
def enkripsi_ecb(data: bytes, kunci: bytes) -> bytes:
    return b"".join(enkripsi_blok(b, kunci) for b in potong(tambah_padding(data)))


def enkripsi_cbc(data: bytes, kunci: bytes, iv: bytes) -> bytes:
    sebelumnya, hasil = iv, b""
    for blok in potong(tambah_padding(data)):
        campuran = bytes(x ^ y for x, y in zip(blok, sebelumnya))
        sebelumnya = enkripsi_blok(campuran, kunci)
        hasil += sebelumnya
    return hasil


def dekripsi_cbc(data: bytes, kunci: bytes, iv: bytes) -> bytes:
    sebelumnya, hasil = iv, b""
    for blok in potong(data):
        asli = dekripsi_blok(blok, kunci)
        hasil += bytes(x ^ y for x, y in zip(asli, sebelumnya))
        sebelumnya = blok
    return buang_padding(hasil)
# --8<-- [end:mode]


# --8<-- [start:utama]
if __name__ == "__main__":
    kunci = b"contoh-kunci-16b"  # contoh saja, kunci asli harus acak
    pesan = b"TRANSFER 1000000" * 2

    ecb = enkripsi_ecb(pesan, kunci)
    print("ECB:")
    for blok in potong(ecb):
        print(" ", blok.hex())

    iv = secrets.token_bytes(UKURAN_BLOK)
    cbc = enkripsi_cbc(pesan, kunci, iv)
    print("CBC:")
    for blok in potong(cbc):
        print(" ", blok.hex())

    print("Dekripsi:", dekripsi_cbc(cbc, kunci, iv).decode())
# --8<-- [end:utama]
