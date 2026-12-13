"""DES untuk belajar. JANGAN dipakai melindungi data sungguhan."""
from des_tabel import E, GESER, IP, IP_BALIK, P, PC1, PC2, S_BOX


# --8<-- [start:dasar]
def permutasi(nilai: int, tabel: list[int], lebar: int) -> int:
    """Susun ulang bit. Bit nomor 1 adalah bit paling kiri dari `lebar` bit."""
    hasil = 0
    for posisi in tabel:
        hasil = (hasil << 1) | ((nilai >> (lebar - posisi)) & 1)
    return hasil


def geser_kiri(nilai: int, langkah: int) -> int:
    """Geser melingkar pada 28 bit."""
    return ((nilai << langkah) | (nilai >> (28 - langkah))) & 0x0FFFFFFF
# --8<-- [end:dasar]


# --8<-- [start:kunci]
def buat_subkunci(kunci: bytes) -> list[int]:
    """Turunkan 16 subkunci 48 bit dari kunci 8 byte."""
    if len(kunci) != 8:
        raise ValueError("Kunci DES harus 8 byte")

    k = permutasi(int.from_bytes(kunci, "big"), PC1, 64)  # 56 bit
    kiri, kanan = k >> 28, k & 0x0FFFFFFF

    subkunci = []
    for langkah in GESER:
        kiri = geser_kiri(kiri, langkah)
        kanan = geser_kiri(kanan, langkah)
        subkunci.append(permutasi((kiri << 28) | kanan, PC2, 56))

    return subkunci
# --8<-- [end:kunci]


# --8<-- [start:sbox]
def substitusi(nilai: int) -> int:
    """Delapan S-box: 48 bit masuk, 32 bit keluar."""
    hasil = 0
    for i in range(8):
        enam = (nilai >> (42 - 6 * i)) & 0b111111
        baris = ((enam >> 4) & 0b10) | (enam & 1)  # bit pertama dan terakhir
        kolom = (enam >> 1) & 0b1111  # empat bit tengah
        hasil = (hasil << 4) | S_BOX[i][baris][kolom]
    return hasil
# --8<-- [end:sbox]


# --8<-- [start:ronde]
def fungsi_f(kanan: int, subkunci: int) -> int:
    diperluas = permutasi(kanan, E, 32)  # 32 -> 48 bit
    campur = diperluas ^ subkunci
    return permutasi(substitusi(campur), P, 32)


def proses_blok(blok: bytes, subkunci: list[int]) -> bytes:
    data = permutasi(int.from_bytes(blok, "big"), IP, 64)
    kiri, kanan = data >> 32, data & 0xFFFFFFFF

    for k in subkunci:  # 16 ronde
        kiri, kanan = kanan, kiri ^ fungsi_f(kanan, k)

    gabung = (kanan << 32) | kiri  # tukar kedua paruh
    return permutasi(gabung, IP_BALIK, 64).to_bytes(8, "big")
# --8<-- [end:ronde]


# --8<-- [start:blok]
def enkripsi_blok(blok: bytes, kunci: bytes) -> bytes:
    return proses_blok(blok, buat_subkunci(kunci))


def dekripsi_blok(blok: bytes, kunci: bytes) -> bytes:
    # Sama persis, hanya urutan subkunci dibalik
    return proses_blok(blok, buat_subkunci(kunci)[::-1])
# --8<-- [end:blok]


# --8<-- [start:utama]
if __name__ == "__main__":
    kunci = bytes.fromhex("133457799BBCDFF1")
    blok = bytes.fromhex("0123456789ABCDEF")

    sandi = enkripsi_blok(blok, kunci)

    print("Plaintext :", blok.hex().upper())
    print("Ciphertext:", sandi.hex().upper())
    print("Dekripsi  :", dekripsi_blok(sandi, kunci).hex().upper())
# --8<-- [end:utama]
