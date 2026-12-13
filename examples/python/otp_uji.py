from otp import ALFABET, buat_kunci, dekripsi, enkripsi


# --8<-- [start:kunci_lain]
def kunci_untuk(ciphertext: str, pesan_palsu: str) -> list[int]:
    """Kunci yang membuat ciphertext terbaca sebagai pesan_palsu."""
    return [
        (ALFABET.index(c) - ALFABET.index(p)) % len(ALFABET)
        for c, p in zip(ciphertext, pesan_palsu)
    ]
# --8<-- [end:kunci_lain]


# --8<-- [start:utama]
if __name__ == "__main__":
    # 1. Satu ciphertext bisa berasal dari pesan apa pun
    sandi = enkripsi("SERANG PAGI", buat_kunci(11))

    for dugaan in ("SERANG PAGI", "MUNDUR SAJA"):
        print(dekripsi(sandi, kunci_untuk(sandi, dugaan)))

    # 2. Huruf tersebar rata
    panjang = "A" * 27000
    hasil = enkripsi(panjang, buat_kunci(len(panjang)))
    jumlah = [hasil.count(h) for h in ALFABET]
    print("Paling sedikit:", min(jumlah), "| paling banyak:", max(jumlah))
# --8<-- [end:utama]
