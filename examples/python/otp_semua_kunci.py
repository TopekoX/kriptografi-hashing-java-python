from itertools import product

from detektor_bahasa import KAMUS
from otp import ALFABET, dekripsi, enkripsi


# --8<-- [start:coba]
def semua_hasil(ciphertext: str) -> set[str]:
    """Dekripsi dengan SEMUA kunci yang mungkin (hanya untuk teks pendek)."""
    semua_kunci = product(range(len(ALFABET)), repeat=len(ciphertext))
    return {dekripsi(ciphertext, list(kunci)) for kunci in semua_kunci}
# --8<-- [end:coba]


# --8<-- [start:utama]
if __name__ == "__main__":
    sandi = enkripsi("IBU", [5, 20, 11])

    hasil = semua_hasil(sandi)
    kata = sorted(k for k in KAMUS if len(k) == 3)
    ditemukan = [k for k in kata if k in hasil]

    print("Ciphertext        :", sandi)
    print("Hasil berbeda     :", len(hasil))
    print("Kata 3 huruf      :", len(ditemukan), "dari", len(kata))
    print("Contoh            :", " ".join(ditemukan[:8]))
# --8<-- [end:utama]
