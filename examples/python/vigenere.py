# --8<-- [start:alfabet]
# Spasi di indeks 0, lalu A di indeks 1 sampai Z di indeks 26
ALFABET = " ABCDEFGHIJKLMNOPQRSTUVWXYZ"
# --8<-- [end:alfabet]


# --8<-- [start:kunci]
def siapkan_kunci(kunci: str) -> str:
    kunci = kunci.upper()

    if not kunci or any(huruf not in ALFABET for huruf in kunci):
        raise ValueError("Kunci harus berisi huruf A-Z atau spasi")

    return kunci
# --8<-- [end:kunci]


# --8<-- [start:enkripsi]
def enkripsi(plaintext: str, kunci: str) -> str:
    kunci = siapkan_kunci(kunci)
    ciphertext = ""
    posisi_kunci = 0

    for huruf in plaintext.upper():
        indeks = ALFABET.find(huruf)

        if indeks == -1:  # di luar alfabet: dibiarkan, kunci tidak maju
            ciphertext += huruf
            continue

        geser = ALFABET.find(kunci[posisi_kunci])
        ciphertext += ALFABET[(indeks + geser) % len(ALFABET)]

        posisi_kunci += 1
        if posisi_kunci == len(kunci):  # kunci habis, ulangi dari awal
            posisi_kunci = 0

    return ciphertext
# --8<-- [end:enkripsi]


# --8<-- [start:dekripsi]
def dekripsi(ciphertext: str, kunci: str) -> str:
    kunci = siapkan_kunci(kunci)
    plaintext = ""
    posisi_kunci = 0

    for huruf in ciphertext.upper():
        indeks = ALFABET.find(huruf)

        if indeks == -1:
            plaintext += huruf
            continue

        geser = ALFABET.find(kunci[posisi_kunci])
        plaintext += ALFABET[(indeks - geser) % len(ALFABET)]  # dikurangi

        posisi_kunci += 1
        if posisi_kunci == len(kunci):
            posisi_kunci = 0

    return plaintext
# --8<-- [end:dekripsi]


# --8<-- [start:utama]
if __name__ == "__main__":
    pesan = "Kriptografi penting untuk mata uang kripto!"
    kunci = "kunci"

    rahasia = enkripsi(pesan, kunci)

    print("Plaintext   :", pesan)
    print("Ciphertext  :", rahasia)
    print("Kunci benar :", dekripsi(rahasia, kunci))
    print("Kunci salah :", dekripsi(rahasia, "meja"))
# --8<-- [end:utama]
