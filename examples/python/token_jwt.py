import base64
import hashlib
import hmac
import json


# --8<-- [start:base64]
def b64(data: bytes) -> str:
    """Base64 versi URL, tanpa tanda = di akhir."""
    return base64.urlsafe_b64encode(data).decode().rstrip("=")


def buka_b64(teks: str) -> bytes:
    return base64.urlsafe_b64decode(teks + "=" * (-len(teks) % 4))
# --8<-- [end:base64]


# --8<-- [start:buat]
def tanda(isi: str, kunci: bytes) -> str:
    return b64(hmac.new(kunci, isi.encode(), hashlib.sha256).digest())


def buat_token(klaim: dict, kunci: bytes) -> str:
    kepala = {"alg": "HS256", "typ": "JWT"}
    bagian = [b64(json.dumps(x, separators=(",", ":")).encode()) for x in (kepala, klaim)]
    isi = ".".join(bagian)
    return isi + "." + tanda(isi, kunci)
# --8<-- [end:buat]


# --8<-- [start:periksa]
def periksa(token: str, kunci: bytes, sekarang: int) -> str:
    bagian = token.split(".")
    if len(bagian) != 3:
        return "bentuk salah"
    kepala, klaim, cap = bagian
    # Algoritma ditentukan server, bukan dibaca dari token.
    if not hmac.compare_digest(cap, tanda(kepala + "." + klaim, kunci)):
        return "tanda tidak cocok"
    if json.loads(buka_b64(klaim))["exp"] <= sekarang:
        return "kedaluwarsa"
    return "sah"
# --8<-- [end:periksa]


# --8<-- [start:serang]
def tebak_kunci(token: str, kamus: list[str]):
    """Kunci pendek bisa ditebak tanpa menghubungi server sama sekali."""
    isi, cap = token.rsplit(".", 1)
    for kata in kamus:
        if tanda(isi, kata.encode()) == cap:
            return kata
    return None
# --8<-- [end:serang]


# --8<-- [start:utama]
if __name__ == "__main__":
    kunci = b"rahasia123"  # sengaja lemah, untuk peragaan
    token = buat_token({"sub": "ani", "peran": "pelanggan", "exp": 2000}, kunci)
    kepala, klaim, cap = token.split(".")
    print("Token :", token)
    print("Isi   :", buka_b64(klaim).decode())
    print("Asli            :", periksa(token, kunci, 1000))
    print("Lewat waktu     :", periksa(token, kunci, 3000))

    palsu = b64(b'{"sub":"ani","peran":"admin","exp":2000}')
    print("Isi diubah      :", periksa(f"{kepala}.{palsu}.{cap}", kunci, 1000))

    tanpa_cap = b64(b'{"alg":"none","typ":"JWT"}') + "." + palsu + "."
    print("Algoritma none  :", periksa(tanpa_cap, kunci, 1000))

    kamus = ["123456", "password", "rahasia", "rahasia123"]
    print("Kunci ditemukan :", tebak_kunci(token, kamus))
# --8<-- [end:utama]
