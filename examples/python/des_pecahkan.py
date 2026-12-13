import time

from des import enkripsi_blok


# --8<-- [start:cari]
def cari_kunci(awalan: bytes, plaintext: bytes, ciphertext: bytes):
    """Cari 2 byte terakhir kunci (14 bit efektif = 16.384 kemungkinan)."""
    for a in range(128):
        for b in range(128):
            # Geser 1 bit: bit paling kanan (parity) tidak dipakai DES
            kunci = awalan + bytes([a << 1, b << 1])

            if enkripsi_blok(plaintext, kunci) == ciphertext:
                return kunci, a * 128 + b + 1

    return None, 128 * 128
# --8<-- [end:cari]


# --8<-- [start:utama]
if __name__ == "__main__":
    rahasia = b"KUNCI-XZ"  # penyerang hanya tahu "KUNCI-"
    plaintext = b"PESAN-01"
    ciphertext = enkripsi_blok(plaintext, rahasia)

    mulai = time.perf_counter()
    kunci, percobaan = cari_kunci(b"KUNCI-", plaintext, ciphertext)
    lama = time.perf_counter() - mulai

    print("Kunci ditemukan :", kunci.decode())
    print("Percobaan       :", percobaan)
    print("Sama dengan asli:", kunci == rahasia)

    laju = percobaan / lama
    tahun = 2**56 / laju / (3600 * 24 * 365)
    print(f"Laju            : {laju:,.0f} kunci/detik")
    print(f"Seluruh 2^56    : {tahun:,.0f} tahun")
# --8<-- [end:utama]
