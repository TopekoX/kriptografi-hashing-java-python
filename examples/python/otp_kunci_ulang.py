from otp import ALFABET, buat_kunci, enkripsi


# --8<-- [start:selisih]
def kurangi(a: str, b: str) -> str:
    """Kurangkan dua teks huruf demi huruf (modulo 27)."""
    return "".join(
        ALFABET[(ALFABET.index(x) - ALFABET.index(y)) % len(ALFABET)]
        for x, y in zip(a, b)
    )
# --8<-- [end:selisih]


# --8<-- [start:utama]
if __name__ == "__main__":
    kunci = buat_kunci(16)
    c1 = enkripsi("SERANG PAGI HARI", kunci)
    c2 = enkripsi("KIRIM BEKAL SAJA", kunci)  # SALAH: kunci dipakai ulang

    selisih = kurangi(c1, c2)  # sama dengan P1 - P2, kuncinya hilang
    dugaan = "SERANG "  # tebakan kata yang mungkin ada di pesan pertama

    for posisi in range(len(selisih) - len(dugaan) + 1):
        potongan = kurangi(dugaan, selisih[posisi:])  # P2 = P1 - selisih
        print(f"Posisi {posisi}: {potongan}")
# --8<-- [end:utama]
