from math import factorial

from caesar import ALFABET  # spasi + A..Z


# --8<-- [start:substitusi]
def alfabet_sandi(kata_kunci: str) -> str:
    """Huruf kata kunci (tanpa ulang) di depan, sisanya menyusul."""
    urut = ""
    for huruf in kata_kunci.upper() + ALFABET[1:]:
        if huruf in ALFABET[1:] and huruf not in urut:
            urut += huruf
    return " " + urut  # spasi tidak diubah


def substitusi(teks: str, kata_kunci: str, buka=False) -> str:
    asal, tujuan = ALFABET, alfabet_sandi(kata_kunci)
    if buka:
        asal, tujuan = tujuan, asal
    return teks.upper().translate(str.maketrans(asal, tujuan))
# --8<-- [end:substitusi]


# --8<-- [start:transposisi]
def urutan_kolom(kunci: str) -> list[int]:
    return sorted(range(len(kunci)), key=lambda i: (kunci[i], i))


def transposisi(teks: str, kunci: str) -> str:
    """Tulis per baris, baca per kolom sesuai urutan abjad kunci."""
    return "".join(teks[k::len(kunci)] for k in urutan_kolom(kunci))


def buka_transposisi(sandi: str, kunci: str) -> str:
    hasil, posisi = [""] * len(sandi), 0
    for k in urutan_kolom(kunci):
        indeks = range(k, len(sandi), len(kunci))
        for i in indeks:
            hasil[i] = sandi[posisi]
            posisi += 1
    return "".join(hasil)
# --8<-- [end:transposisi]


# --8<-- [start:utama]
if __name__ == "__main__":
    pesan = "SERANG BENTENG SAAT FAJAR"

    print("Alfabet asal :", ALFABET[1:])
    print("Alfabet sandi:", alfabet_sandi("RAHASIA")[1:])
    s = substitusi(pesan, "RAHASIA")
    print("Substitusi   :", s)
    print("Dibuka       :", substitusi(s, "RAHASIA", buka=True))

    t = transposisi(pesan, "KUNCI")
    print("Transposisi  :", t)
    print("Dibuka       :", buka_transposisi(t, "KUNCI"))
    print("Huruf sama   :", sorted(t) == sorted(pesan))
    print("Kunci substitusi: 26! =", factorial(26))
# --8<-- [end:utama]
