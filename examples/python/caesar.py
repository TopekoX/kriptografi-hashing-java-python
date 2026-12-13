# --8<-- [start:alfabet]
# Spasi ada di indeks 0, lalu A di indeks 1, B di indeks 2, dan seterusnya
ALFABET = " ABCDEFGHIJKLMNOPQRSTUVWXYZ"
KUNCI = 3
# --8<-- [end:alfabet]


# --8<-- [start:enkripsi]
def enkripsi(plaintext: str, kunci: int) -> str:
    ciphertext = ""

    # upper(): cipher tidak membedakan huruf besar dan kecil
    for huruf in plaintext.upper():
        indeks = ALFABET.find(huruf)

        if indeks == -1:  # karakter di luar alfabet dibiarkan
            ciphertext += huruf
            continue

        baru = (indeks + kunci) % len(ALFABET)
        ciphertext += ALFABET[baru]

    return ciphertext
# --8<-- [end:enkripsi]


# --8<-- [start:dekripsi]
def dekripsi(ciphertext: str, kunci: int) -> str:
    plaintext = ""

    for huruf in ciphertext:
        indeks = ALFABET.find(huruf)

        if indeks == -1:
            plaintext += huruf
            continue

        asal = (indeks - kunci) % len(ALFABET)  # dikurangi, bukan ditambah
        plaintext += ALFABET[asal]

    return plaintext
# --8<-- [end:dekripsi]


# --8<-- [start:utama]
if __name__ == "__main__":
    pesan = "Belajar kriptografi itu seru!"

    rahasia = enkripsi(pesan, KUNCI)

    print("Plaintext :", pesan)
    print("Ciphertext:", rahasia)
    print("Dekripsi  :", dekripsi(rahasia, KUNCI))
# --8<-- [end:utama]
