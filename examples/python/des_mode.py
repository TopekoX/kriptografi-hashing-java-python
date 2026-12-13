import secrets

from des import buat_subkunci, proses_blok

UKURAN_BLOK = 8


# --8<-- [start:padding]
def tambah_padding(data: bytes) -> bytes:
    """PKCS#5: tambahkan n byte bernilai n (1 sampai 8)."""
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


# --8<-- [start:ecb]
def enkripsi_ecb(data: bytes, kunci: bytes) -> bytes:
    # Setiap blok dienkripsi sendiri-sendiri
    sub = buat_subkunci(kunci)
    return b"".join(proses_blok(b, sub) for b in potong(tambah_padding(data)))
# --8<-- [end:ecb]


# --8<-- [start:cbc]
def xor(a: bytes, b: bytes) -> bytes:
    return bytes(x ^ y for x, y in zip(a, b))


def enkripsi_cbc(data: bytes, kunci: bytes, iv: bytes) -> bytes:
    sub = buat_subkunci(kunci)
    sebelumnya, hasil = iv, b""

    for blok in potong(tambah_padding(data)):
        sebelumnya = proses_blok(xor(blok, sebelumnya), sub)
        hasil += sebelumnya

    return hasil


def dekripsi_cbc(data: bytes, kunci: bytes, iv: bytes) -> bytes:
    sub = buat_subkunci(kunci)[::-1]
    sebelumnya, hasil = iv, b""

    for blok in potong(data):
        hasil += xor(proses_blok(blok, sub), sebelumnya)
        sebelumnya = blok

    return buang_padding(hasil)
# --8<-- [end:cbc]


# --8<-- [start:utama]
if __name__ == "__main__":
    kunci = b"RAHASIA1"  # 8 byte; contoh saja, kunci asli harus acak
    pesan = b"TRANSFER" * 3

    ecb = enkripsi_ecb(pesan, kunci)
    print("ECB:", " ".join(b.hex() for b in potong(ecb)))

    iv = secrets.token_bytes(UKURAN_BLOK)
    cbc = enkripsi_cbc(pesan, kunci, iv)
    print("CBC:", " ".join(b.hex() for b in potong(cbc)))

    print("Dekripsi:", dekripsi_cbc(cbc, kunci, iv).decode())
# --8<-- [end:utama]
