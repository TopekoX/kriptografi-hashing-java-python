import hashlib
import hmac
import secrets

PUTARAN = 600_000
DAFTAR_UMUM = ["123456", "password", "qwerty", "rahasia", "bismillah"]


def sha(teks: str) -> str:
    return hashlib.sha256(teks.encode()).hexdigest()


# --8<-- [start:simpan]
def turunkan(sandi: str, salt: bytes) -> bytes:
    return hashlib.pbkdf2_hmac("sha256", sandi.encode(), salt, PUTARAN)


def daftar(sandi: str):
    salt = secrets.token_bytes(16)  # unik untuk tiap pengguna
    return salt, turunkan(sandi, salt)


def masuk(sandi: str, salt: bytes, tersimpan: bytes) -> bool:
    return hmac.compare_digest(turunkan(sandi, salt), tersimpan)
# --8<-- [end:simpan]


# --8<-- [start:kamus]
def tebak(hash_bocor: str):
    """Serang hash SHA-256 polos dengan daftar kata sandi umum."""
    for kata in DAFTAR_UMUM:
        if sha(kata) == hash_bocor:
            return kata
    return None
# --8<-- [end:kamus]


# --8<-- [start:berkas]
def sidik_berkas(lokasi) -> str:
    h = hashlib.sha256()
    with open(lokasi, "rb") as berkas:
        for potongan in iter(lambda: berkas.read(8192), b""):
            h.update(potongan)
    return h.hexdigest()
# --8<-- [end:berkas]


# --8<-- [start:utama]
if __name__ == "__main__":
    print("1. SHA-256 polos")
    andi, budi = sha("rahasia"), sha("rahasia")
    print("   Sandi sama, hash sama :", andi == budi)
    print("   Hasil tebakan         :", tebak(andi))

    print("2. PBKDF2 dengan salt")
    salt_a, hash_a = daftar("rahasia")
    salt_b, hash_b = daftar("rahasia")
    print("   Sandi sama, hash sama :", hash_a == hash_b)
    print("   Sandi benar diterima  :", masuk("rahasia", salt_a, hash_a))
    print("   Sandi salah diterima  :", masuk("Rahasia", salt_a, hash_a))

    print("3. Keutuhan berkas")
    with open("contoh.txt", "wb") as f:
        f.write(b"Laporan akhir tahun\n" * 1000)
    awal = sidik_berkas("contoh.txt")
    print("   SHA-256 :", awal[:32] + "...")
    with open("contoh.txt", "ab") as f:
        f.write(b".")
    print("   Masih sama setelah diubah:", sidik_berkas("contoh.txt") == awal)
# --8<-- [end:utama]
