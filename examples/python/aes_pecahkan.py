import time

from aes import enkripsi_blok


# --8<-- [start:cari]
def cari_kunci(awalan: bytes, plaintext: bytes, ciphertext: bytes):
    """Cari 12 bit terakhir kunci (4.096 kemungkinan)."""
    for nilai in range(4096):
        kunci = awalan[:14] + bytes([awalan[14] | (nilai >> 8), nilai & 0xFF])

        if enkripsi_blok(plaintext, kunci) == ciphertext:
            return kunci, nilai + 1

    return None, 4096
# --8<-- [end:cari]


# --8<-- [start:utama]
if __name__ == "__main__":
    rahasia = b"kunci-rahasia-AB"  # 16 byte
    plaintext = b"PESAN-0000000001"
    ciphertext = enkripsi_blok(plaintext, rahasia)

    # Penyerang tahu 14 byte pertama dan 4 bit atas byte ke-15
    awalan = rahasia[:14] + bytes([rahasia[14] & 0xF0, 0])

    mulai = time.perf_counter()
    kunci, percobaan = cari_kunci(awalan, plaintext, ciphertext)
    lama = time.perf_counter() - mulai

    print("Kunci ditemukan:", kunci.decode())
    print("Percobaan      :", percobaan)

    laju = percobaan / lama
    tahun = 2**128 / laju / (3600 * 24 * 365)
    print(f"Laju           : {laju:,.0f} kunci/detik")
    print(f"Seluruh 2^128  : {tahun:.1e} tahun")
# --8<-- [end:utama]
