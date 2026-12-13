from des_tabel import S_BOX


# --8<-- [start:sbox]
def s(nomor: int, masukan: int) -> int:
    """Keluaran S-box ke-`nomor` (1 sampai 8) untuk masukan 6 bit."""
    baris = ((masukan >> 4) & 0b10) | (masukan & 1)
    kolom = (masukan >> 1) & 0b1111
    return S_BOX[nomor - 1][baris][kolom]


def paritas(nilai: int) -> int:
    """XOR semua bit."""
    return bin(nilai).count("1") % 2
# --8<-- [end:sbox]


# --8<-- [start:linear]
def hitung_linear(nomor: int, topeng_masuk: int, topeng_keluar: int) -> int:
    """Berapa dari 64 masukan yang memenuhi persamaan linear."""
    return sum(
        paritas(x & topeng_masuk) == paritas(s(nomor, x) & topeng_keluar)
        for x in range(64)
    )
# --8<-- [end:linear]


# --8<-- [start:diferensial]
def tabel_selisih(nomor: int, selisih_masuk: int) -> list[int]:
    """Berapa kali setiap selisih keluaran (0..15) muncul."""
    jumlah = [0] * 16
    for x in range(64):
        jumlah[s(nomor, x) ^ s(nomor, x ^ selisih_masuk)] += 1
    return jumlah
# --8<-- [end:diferensial]


# --8<-- [start:utama]
if __name__ == "__main__":
    print("Linear S5     :", hitung_linear(5, 0b010000, 0b1111), "dari 64")

    jumlah = tabel_selisih(1, 0x34)
    print("Selisih S1    :", jumlah)
    print("Paling sering :", jumlah.index(max(jumlah)), "sebanyak", max(jumlah))
# --8<-- [end:utama]
