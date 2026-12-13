import base64
import hashlib
import secrets

E = 65537


def _prima(bit: int) -> int:
    while True:
        n = secrets.randbits(bit) | (1 << (bit - 1)) | 1
        if all(pow(a, n - 1, n) == 1 for a in (2, 3, 5, 7, 11, 13, 17, 19, 23)):
            return n


# --8<-- [start:kunci]
def buat_kunci():
    """Pasangan kunci RSA kecil, hanya untuk memperagakan alur."""
    while True:
        p, q = _prima(512), _prima(512)
        phi = (p - 1) * (q - 1)
        if p != q and phi % E:
            return pow(E, -1, phi), p * q  # privat, publik


def sidik_jari(publik: int) -> str:
    isi = publik.to_bytes((publik.bit_length() + 7) // 8, "big")
    return "SHA256:" + base64.b64encode(hashlib.sha256(isi).digest()).decode().rstrip("=")
# --8<-- [end:kunci]


# --8<-- [start:tanda]
def _angka(data: bytes, n: int) -> int:
    return int.from_bytes(hashlib.sha256(data).digest(), "big") % n


def tanda_tangani(data: bytes, privat: int, n: int) -> int:
    return pow(_angka(data, n), privat, n)


def cocok(data: bytes, cap: int, n: int) -> bool:
    return pow(cap, E, n) == _angka(data, n)
# --8<-- [end:tanda]


# --8<-- [start:klien]
def periksa_server(catatan: dict, nama: str, publik: int) -> str:
    """Seperti berkas known_hosts: percaya pada pertemuan pertama."""
    jari = sidik_jari(publik)
    if nama not in catatan:
        catatan[nama] = jari
        return "baru, dicatat"
    return "dikenal" if catatan[nama] == jari else "BERUBAH, batalkan"
# --8<-- [end:klien]


# --8<-- [start:masuk]
def masuk(terdaftar: set, publik: int, privat: int, sesi: bytes) -> bool:
    """Klien menandatangani nomor sesi; kunci privat tidak pernah dikirim."""
    if publik not in terdaftar:  # seperti berkas authorized_keys
        return False
    cap = tanda_tangani(sesi, privat, publik)
    return cocok(sesi, cap, publik)
# --8<-- [end:masuk]


# --8<-- [start:utama]
if __name__ == "__main__":
    ani_privat, ani_publik = buat_kunci()
    _, server_publik = buat_kunci()
    _, palsu_publik = buat_kunci()

    catatan = {}
    print("Sambungan 1     :", periksa_server(catatan, "server.contoh", server_publik))
    print("Sambungan 2     :", periksa_server(catatan, "server.contoh", server_publik))
    print("Server ditukar  :", periksa_server(catatan, "server.contoh", palsu_publik))

    terdaftar = {ani_publik}
    sesi = secrets.token_bytes(32)
    print("Ani masuk       :", masuk(terdaftar, ani_publik, ani_privat, sesi))

    lain_privat, lain_publik = buat_kunci()
    print("Kunci asing     :", masuk(terdaftar, lain_publik, lain_privat, sesi))
    print("Tanpa privat Ani:", masuk(terdaftar, ani_publik, lain_privat, sesi))

    cap_lama = tanda_tangani(sesi, ani_privat, ani_publik)
    print("Cap lama dipakai:", cocok(secrets.token_bytes(32), cap_lama, ani_publik))
# --8<-- [end:utama]
