import hashlib
import hmac


def hmac_sha(kunci: bytes, data: bytes) -> bytes:
    return hmac.new(kunci, data, hashlib.sha256).digest()


# --8<-- [start:pbkdf2]
def pbkdf2(sandi: bytes, salt: bytes, putaran: int, panjang: int = 32) -> bytes:
    hasil, nomor = b"", 1
    while len(hasil) < panjang:
        u = hmac_sha(sandi, salt + nomor.to_bytes(4, "big"))
        t = int.from_bytes(u, "big")
        for _ in range(putaran - 1):  # sengaja diperlambat
            u = hmac_sha(sandi, u)
            t ^= int.from_bytes(u, "big")
        hasil += t.to_bytes(32, "big")
        nomor += 1
    return hasil[:panjang]
# --8<-- [end:pbkdf2]


# --8<-- [start:hkdf]
def hkdf(rahasia: bytes, salt: bytes, info: bytes, panjang: int) -> bytes:
    """RFC 5869: ekstrak, lalu kembangkan."""
    prk = hmac_sha(salt, rahasia)
    t, hasil, i = b"", b"", 1
    while len(hasil) < panjang:
        t = hmac_sha(prk, t + info + bytes([i]))
        hasil += t
        i += 1
    return hasil[:panjang]
# --8<-- [end:hkdf]


# --8<-- [start:utama]
if __name__ == "__main__":
    k = pbkdf2(b"rahasia", b"garam-unik", 100_000)
    print("PBKDF2 :", k.hex())
    print("Cocok pustaka:",
          k == hashlib.pbkdf2_hmac("sha256", b"rahasia", b"garam-unik", 100_000))

    # vektor uji pertama RFC 5869
    okm = hkdf(bytes([0x0B]) * 22, bytes(range(13)), bytes(range(0xF0, 0xFA)), 42)
    print("HKDF   :", okm.hex())

    induk = b"rahasia bersama dari Diffie-Hellman"
    enk = hkdf(induk, b"sesi-1", b"enkripsi", 16)
    mac = hkdf(induk, b"sesi-1", b"mac", 16)
    print("Kunci enkripsi:", enk.hex())
    print("Kunci MAC     :", mac.hex())
    print("Sama          :", enk == mac)
# --8<-- [end:utama]


def demo_scrypt() -> None:
    # --8<-- [start:scrypt]
    kunci = hashlib.scrypt(b"rahasia", salt=b"garam-unik",
                           n=2**14, r=8, p=1, dklen=32)  # memakai 16 MiB
    print("scrypt :", kunci.hex())
    # --8<-- [end:scrypt]


if __name__ == "__main__":
    demo_scrypt()
