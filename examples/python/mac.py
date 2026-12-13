import hashlib
import hmac


# --8<-- [start:manual]
def hmac_manual(kunci: bytes, pesan: bytes) -> bytes:
    """HMAC-SHA256 ditulis sesuai definisinya."""
    if len(kunci) > 64:
        kunci = hashlib.sha256(kunci).digest()
    kunci = kunci.ljust(64, b"\x00")
    dalam = hashlib.sha256(bytes(b ^ 0x36 for b in kunci) + pesan).digest()
    return hashlib.sha256(bytes(b ^ 0x5C for b in kunci) + dalam).digest()
# --8<-- [end:manual]


# --8<-- [start:periksa]
def buat_tag(kunci: bytes, pesan: bytes) -> bytes:
    return hmac.new(kunci, pesan, hashlib.sha256).digest()


def periksa(kunci: bytes, pesan: bytes, tag: bytes) -> bool:
    # compare_digest: waktunya tidak membocorkan posisi yang salah
    return hmac.compare_digest(buat_tag(kunci, pesan), tag)
# --8<-- [end:periksa]


# --8<-- [start:utama]
if __name__ == "__main__":
    kunci = b"kunci-mac-rahasia"  # contoh; kunci asli harus acak
    pesan = b"KIRIM UANG 100 RIBU KE REKENING BUDI"

    tag = buat_tag(kunci, pesan)
    print("Tag          :", tag.hex())
    print("Cara manual  :", hmac_manual(kunci, pesan) == tag)
    print("Pesan asli   :", periksa(kunci, pesan, tag))
    print("Pesan diubah :", periksa(kunci, pesan.replace(b"100", b"999"), tag))
    print("Kunci salah  :", periksa(b"tebakan", pesan, tag))
# --8<-- [end:utama]
