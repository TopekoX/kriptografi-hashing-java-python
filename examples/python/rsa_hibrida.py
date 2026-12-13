import hashlib
import hmac
import secrets

from aes import enkripsi_blok
from rsa_dasar import buat_kunci

PANJANG_HASH = 32  # SHA-256


# --8<-- [start:oaep]
def xor(a: bytes, b: bytes) -> bytes:
    return bytes(x ^ y for x, y in zip(a, b))


def mgf1(benih: bytes, panjang: int) -> bytes:
    """Perpanjang benih dengan SHA-256 sampai panjang yang diminta."""
    hasil = b""
    penghitung = 0
    while len(hasil) < panjang:
        hasil += hashlib.sha256(benih + penghitung.to_bytes(4, "big")).digest()
        penghitung += 1
    return hasil[:panjang]


def enkripsi_oaep(pesan: bytes, publik) -> bytes:
    e, n = publik
    k = (n.bit_length() + 7) // 8
    isian = k - len(pesan) - 2 * PANJANG_HASH - 2
    if isian < 0:
        raise ValueError("Pesan terlalu panjang")

    blok = hashlib.sha256(b"").digest() + bytes(isian) + b"\x01" + pesan
    benih = secrets.token_bytes(PANJANG_HASH)  # unsur acak
    blok = xor(blok, mgf1(benih, len(blok)))
    benih = xor(benih, mgf1(blok, PANJANG_HASH))

    m = int.from_bytes(b"\x00" + benih + blok, "big")
    return pow(m, e, n).to_bytes(k, "big")


def dekripsi_oaep(sandi: bytes, privat) -> bytes:
    d, n = privat
    k = (n.bit_length() + 7) // 8
    em = pow(int.from_bytes(sandi, "big"), d, n).to_bytes(k, "big")

    benih, blok = em[1:1 + PANJANG_HASH], em[1 + PANJANG_HASH:]
    benih = xor(benih, mgf1(blok, PANJANG_HASH))
    blok = xor(blok, mgf1(benih, len(blok)))

    label, sisa = blok[:PANJANG_HASH], blok[PANJANG_HASH:].lstrip(b"\x00")
    if em[0] != 0 or label != hashlib.sha256(b"").digest() or sisa[:1] != b"\x01":
        raise ValueError("Dekripsi gagal")
    return sisa[1:]
# --8<-- [end:oaep]


# --8<-- [start:simetris]
def aes_ctr(data: bytes, kunci: bytes, nonce: bytes) -> bytes:
    hasil = b""
    for i in range(0, len(data), 16):
        aliran = enkripsi_blok(nonce + (i // 16).to_bytes(4, "big"), kunci)
        hasil += xor(data[i:i + 16], aliran)
    return hasil


def turunkan(sesi: bytes):
    """Dua kunci berbeda: satu untuk enkripsi, satu untuk tag."""
    return (hashlib.sha256(b"enk" + sesi).digest(),
            hashlib.sha256(b"mac" + sesi).digest())
# --8<-- [end:simetris]


# --8<-- [start:hibrida]
def kirim(pesan: bytes, publik):
    sesi = secrets.token_bytes(32)
    kunci_enk, kunci_mac = turunkan(sesi)
    nonce = secrets.token_bytes(12)
    sandi = aes_ctr(pesan, kunci_enk, nonce)
    tag = hmac.new(kunci_mac, nonce + sandi, hashlib.sha256).digest()
    return enkripsi_oaep(sesi, publik), nonce, sandi, tag


def terima(paket, privat) -> bytes:
    sesi_terkunci, nonce, sandi, tag = paket
    kunci_enk, kunci_mac = turunkan(dekripsi_oaep(sesi_terkunci, privat))
    harapan = hmac.new(kunci_mac, nonce + sandi, hashlib.sha256).digest()
    if not hmac.compare_digest(tag, harapan):
        raise ValueError("Pesan telah diubah")
    return aes_ctr(sandi, kunci_enk, nonce)
# --8<-- [end:hibrida]


# --8<-- [start:utama]
if __name__ == "__main__":
    publik, privat = buat_kunci(2048)
    pesan = b"Laporan keuangan bulan ini sudah siap. " * 10
    paket = kirim(pesan, publik)

    print("Panjang pesan          :", len(pesan), "byte")
    print("Kunci sesi terenkripsi :", len(paket[0]), "byte")
    print("Pesan diterima utuh    :", terima(paket, privat) == pesan)

    sesi_terkunci, nonce, sandi, tag = paket
    diubah = bytes([sandi[0] ^ 1]) + sandi[1:]
    try:
        terima((sesi_terkunci, nonce, diubah, tag), privat)
    except ValueError as galat:
        print("Ciphertext diubah      :", galat)
# --8<-- [end:utama]
