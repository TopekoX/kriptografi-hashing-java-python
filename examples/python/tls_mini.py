import hashlib
import hmac
import secrets

from ecc import P256
from ecdh import buat_kunci, rahasia_bersama
from ecdsa import periksa, tanda_tangani
from rsa_hibrida import aes_ctr, turunkan


def ke_byte(titik) -> bytes:
    return b"".join(v.to_bytes(32, "big") for v in titik)


# --8<-- [start:jabat]
def jabat_tangan(identitas_server, publik_tepercaya):
    """Kembalikan (kunci klien, kunci server)."""
    # 1. Klien mengirim kunci ECDH sementara
    a, A = buat_kunci(P256)
    # 2. Server membalas, dan MENANDATANGANI kedua kunci
    b, B = buat_kunci(P256)
    tanda = tanda_tangani(ke_byte(A) + ke_byte(B), identitas_server)
    # 3. Klien memeriksa tanda tangan dengan kunci publik yang dipercaya
    if not periksa(ke_byte(A) + ke_byte(B), tanda, publik_tepercaya):
        raise ValueError("Server tidak bisa dipercaya")
    # 4. Keduanya memperoleh rahasia yang sama
    return rahasia_bersama(P256, a, B), rahasia_bersama(P256, b, A)
# --8<-- [end:jabat]


# --8<-- [start:data]
def kunci_data(pesan: bytes, sesi: bytes):
    kunci_enk, kunci_mac = turunkan(sesi)
    nonce = secrets.token_bytes(12)
    sandi = aes_ctr(pesan, kunci_enk, nonce)
    return nonce, sandi, hmac.new(kunci_mac, nonce + sandi, hashlib.sha256).digest()


def buka_data(paket, sesi: bytes) -> bytes:
    nonce, sandi, tag = paket
    kunci_enk, kunci_mac = turunkan(sesi)
    harapan = hmac.new(kunci_mac, nonce + sandi, hashlib.sha256).digest()
    if not hmac.compare_digest(tag, harapan):
        raise ValueError("Data diubah")
    return aes_ctr(sandi, kunci_enk, nonce)
# --8<-- [end:data]


# --8<-- [start:utama]
if __name__ == "__main__":
    identitas, publik = buat_kunci(P256)  # milik server asli

    klien, server = jabat_tangan(identitas, publik)
    print("Kunci sesi sama :", klien == server)
    paket = kunci_data(b"GET /saldo", klien)
    print("Server membaca  :", buka_data(paket, server).decode())

    palsu, _ = buat_kunci(P256)  # penyerang tidak punya kunci asli
    try:
        jabat_tangan(palsu, publik)
    except ValueError as galat:
        print("Server palsu    :", galat)
# --8<-- [end:utama]
