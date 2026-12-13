from caesar import ALFABET, enkripsi


# --8<-- [start:hitung]
def hitung_frekuensi(teks: str) -> dict[str, int]:
    # Semua huruf dimulai dari nol
    frekuensi = {huruf: 0 for huruf in ALFABET}

    for huruf in teks.upper():
        if huruf in frekuensi:  # karakter lain diabaikan
            frekuensi[huruf] += 1

    return frekuensi
# --8<-- [end:hitung]


# --8<-- [start:tampil]
def tampilkan(frekuensi: dict[str, int], jumlah: int = 8) -> None:
    urut = sorted(frekuensi.items(), key=lambda item: item[1], reverse=True)

    for huruf, banyak in urut[:jumlah]:
        nama = "spasi" if huruf == " " else huruf
        print(f"{nama:5} {banyak:3} {'#' * banyak}")
# --8<-- [end:tampil]


# --8<-- [start:utama]
TEKS = (
    "Kriptografi adalah ilmu untuk menjaga kerahasiaan pesan. Pengirim "
    "mengubah pesan asli menjadi pesan sandi dengan sebuah kunci, lalu "
    "penerima mengembalikannya dengan kunci yang sama. Tanpa kunci, orang "
    "lain diharapkan tidak bisa membaca isinya."
)

if __name__ == "__main__":
    print("Teks asli")
    tampilkan(hitung_frekuensi(TEKS))

    print("\nSetelah dienkripsi dengan kunci 3")
    tampilkan(hitung_frekuensi(enkripsi(TEKS, 3)))
# --8<-- [end:utama]
