from aes import (S_BOX, campur_kolom, ekspansi_kunci, enkripsi_blok,
                 geser_baris, tambah_kunci)

KUNCI = bytes(range(16))
BLOK = bytes.fromhex("00112233445566778899aabbccddeeff")


# --8<-- [start:dasar]
def balik_bit(data: bytes, nomor: int) -> bytes:
    """Salinan `data` dengan satu bit dibalik (nomor 0 sampai 127)."""
    hasil = bytearray(data)
    hasil[nomor // 8] ^= 0x80 >> (nomor % 8)
    return bytes(hasil)


def bit_beda(a: bytes, b: bytes) -> int:
    return sum(bin(x ^ y).count("1") for x, y in zip(a, b))
# --8<-- [end:dasar]


# --8<-- [start:longsor]
def rata_rata_longsor(ubah_kunci: bool) -> float:
    """Balik tiap bit (128 kali), hitung rata-rata bit ciphertext yang berubah."""
    asli = enkripsi_blok(BLOK, KUNCI)
    total = 0

    for i in range(128):
        if ubah_kunci:
            baru = enkripsi_blok(BLOK, balik_bit(KUNCI, i))
        else:
            baru = enkripsi_blok(balik_bit(BLOK, i), KUNCI)
        total += bit_beda(asli, baru)

    return total / 128
# --8<-- [end:longsor]


# --8<-- [start:ronde]
def jejak(blok: bytes) -> list[bytes]:
    """State setelah setiap ronde (AES-128)."""
    kr = ekspansi_kunci(KUNCI)
    s = tambah_kunci(list(blok), kr[0])
    hasil = []

    for ronde in range(1, 11):
        s = geser_baris([S_BOX[b] for b in s])
        if ronde < 10:
            s = campur_kolom(s)
        s = tambah_kunci(s, kr[ronde])
        hasil.append(bytes(s))

    return hasil
# --8<-- [end:ronde]


# --8<-- [start:utama]
if __name__ == "__main__":
    print(f"Ubah 1 bit plaintext: {rata_rata_longsor(False):.1f} dari 128 bit berubah")
    print(f"Ubah 1 bit kunci    : {rata_rata_longsor(True):.1f} dari 128 bit berubah")

    print("\nRonde | byte beda | bit beda")
    pasangan = zip(jejak(BLOK), jejak(balik_bit(BLOK, 0)))
    for ronde, (a, b) in enumerate(pasangan, start=1):
        byte_beda = sum(x != y for x, y in zip(a, b))
        print(f"{ronde:5} | {byte_beda:9} | {bit_beda(a, b):8}")
# --8<-- [end:utama]
