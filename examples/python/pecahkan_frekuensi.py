from caesar import ALFABET, dekripsi, enkripsi
from frekuensi import TEKS, hitung_frekuensi


# --8<-- [start:tebak]
def tebak_kunci(ciphertext: str, huruf_umum: str = "A") -> int:
    frekuensi = hitung_frekuensi(ciphertext)

    # Huruf yang paling sering muncul di ciphertext
    teratas = max(frekuensi, key=frekuensi.get)

    # Jarak dari huruf yang diperkirakan ke huruf yang terlihat
    return (ALFABET.index(teratas) - ALFABET.index(huruf_umum)) % len(ALFABET)
# --8<-- [end:tebak]


# --8<-- [start:utama]
if __name__ == "__main__":
    rahasia = enkripsi(TEKS, 8)

    # 1. Menebak bahwa karakter tersering adalah spasi (meleset)
    print("Asumsi spasi, kunci:", tebak_kunci(rahasia, " "))

    # 2. Menebak bahwa karakter tersering adalah A (tepat)
    kunci = tebak_kunci(rahasia, "A")
    print("Asumsi A, kunci    :", kunci)
    print(dekripsi(rahasia, kunci)[:49])

    # 3. Teks terlalu pendek: tebakan meleset
    print("Teks pendek, kunci :", tebak_kunci(enkripsi("ZEBRA ZOO", 8)))
# --8<-- [end:utama]
