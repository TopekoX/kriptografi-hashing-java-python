import base64
import hashlib
import hmac
import secrets
import struct
import time


# --8<-- [start:hotp]
def hotp(rahasia: bytes, penghitung: int, digit: int = 6) -> str:
    """Kode sekali pakai berbasis penghitung (RFC 4226)."""
    mac = hmac.new(rahasia, struct.pack(">Q", penghitung), hashlib.sha1).digest()
    awal = mac[-1] & 0x0F  # 4 bit terakhir menunjuk posisi potong
    angka = int.from_bytes(mac[awal:awal + 4], "big") & 0x7FFFFFFF
    return str(angka % 10**digit).zfill(digit)
# --8<-- [end:hotp]


# --8<-- [start:totp]
def totp(rahasia: bytes, waktu: int, digit: int = 6, langkah: int = 30) -> str:
    """Penghitungnya adalah nomor jendela 30 detik (RFC 6238)."""
    return hotp(rahasia, waktu // langkah, digit)


def periksa(rahasia: bytes, kode: str, waktu: int, toleransi: int = 1) -> bool:
    """Terima juga jendela sebelum dan sesudahnya, karena jam bisa meleset."""
    sah = False
    for geser in range(-toleransi, toleransi + 1):
        sah |= hmac.compare_digest(totp(rahasia, waktu + geser * 30), kode)
    return sah
# --8<-- [end:totp]


# --8<-- [start:qr]
def alamat_otpauth(rahasia: bytes, akun: str, penerbit: str) -> str:
    """Teks yang biasanya diubah menjadi kode QR."""
    teks = base64.b32encode(rahasia).decode().rstrip("=")
    return f"otpauth://totp/{penerbit}:{akun}?secret={teks}&issuer={penerbit}"
# --8<-- [end:qr]


# --8<-- [start:utama]
if __name__ == "__main__":
    uji = b"12345678901234567890"  # kunci uji resmi RFC, bukan untuk dipakai
    print("Uji RFC 6238  :", totp(uji, 59, digit=8))
    print("Waktu 59      :", totp(uji, 59))
    print("Waktu 60      :", totp(uji, 60))

    kode = totp(uji, 59)
    print("Diperiksa 75  :", periksa(uji, kode, 75))
    print("Diperiksa 125 :", periksa(uji, kode, 125))
    print(alamat_otpauth(uji, "ani", "TokoContoh"))

    baru = secrets.token_bytes(20)  # kunci sungguhan selalu acak
    print("Kode sekarang :", len(totp(baru, int(time.time()))), "digit")
# --8<-- [end:utama]
