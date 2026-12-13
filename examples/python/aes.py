"""AES untuk belajar. JANGAN dipakai melindungi data sungguhan."""


# --8<-- [start:gf]
def kali2(a: int) -> int:
    """Kali 2 di GF(2^8): geser kiri, lalu XOR 0x1B jika meluap."""
    a <<= 1
    return a ^ 0x11B if a & 0x100 else a


def kali(a: int, b: int) -> int:
    """Perkalian di GF(2^8). Penjumlahannya adalah XOR."""
    hasil = 0
    while b:
        if b & 1:
            hasil ^= a
        a = kali2(a)
        b >>= 1
    return hasil
# --8<-- [end:gf]


# --8<-- [start:sbox]
def _putar(x: int, n: int) -> int:
    return ((x << n) | (x >> (8 - n))) & 0xFF


def _isi_sbox(x: int) -> int:
    # 1. kebalikan perkalian (0 tetap 0)
    b = next((y for y in range(256) if kali(x, y) == 1), 0)
    # 2. transformasi affine
    return b ^ _putar(b, 1) ^ _putar(b, 2) ^ _putar(b, 3) ^ _putar(b, 4) ^ 0x63


S_BOX = [_isi_sbox(x) for x in range(256)]
S_BALIK = [S_BOX.index(x) for x in range(256)]
# --8<-- [end:sbox]


# --8<-- [start:kunci]
def ekspansi_kunci(kunci: bytes) -> list[bytes]:
    """Kunci 16/24/32 byte menjadi 11/13/15 kunci ronde @ 16 byte."""
    if len(kunci) not in (16, 24, 32):
        raise ValueError("Kunci AES harus 16, 24, atau 32 byte")

    nk = len(kunci) // 4  # banyak word pada kunci
    ronde = nk + 6  # 10, 12, atau 14
    w = [list(kunci[4 * i:4 * i + 4]) for i in range(nk)]
    rcon = 1

    for i in range(nk, 4 * (ronde + 1)):
        t = w[i - 1]
        if i % nk == 0:
            t = [S_BOX[b] for b in t[1:] + t[:1]]  # putar, lalu S-box
            t[0] ^= rcon
            rcon = kali2(rcon)
        elif nk == 8 and i % nk == 4:  # tambahan khusus AES-256
            t = [S_BOX[b] for b in t]
        w.append([a ^ b for a, b in zip(w[i - nk], t)])

    return [bytes(sum(w[i:i + 4], [])) for i in range(0, len(w), 4)]
# --8<-- [end:kunci]


# --8<-- [start:operasi]
# State: 16 byte, disusun per kolom. Baris r, kolom c ada di indeks r + 4c.
def tambah_kunci(state: list[int], kunci_ronde: bytes) -> list[int]:
    return [s ^ k for s, k in zip(state, kunci_ronde)]


def geser_baris(state: list[int], arah: int = 1) -> list[int]:
    # Baris r digeser melingkar ke kiri r langkah (arah -1: ke kanan)
    return [state[r + 4 * ((c + arah * r) % 4)] for c in range(4) for r in range(4)]


def campur_kolom(state: list[int], baris_pertama=(2, 3, 1, 1)) -> list[int]:
    hasil = []
    for c in range(4):
        kolom = state[4 * c:4 * c + 4]
        for r in range(4):
            nilai = 0
            for i in range(4):
                nilai ^= kali(kolom[i], baris_pertama[(i - r) % 4])
            hasil.append(nilai)
    return hasil
# --8<-- [end:operasi]


# --8<-- [start:blok]
def enkripsi_blok(blok: bytes, kunci: bytes) -> bytes:
    kr = ekspansi_kunci(kunci)
    s = tambah_kunci(list(blok), kr[0])

    for k in kr[1:-1]:
        s = [S_BOX[b] for b in s]
        s = geser_baris(s)
        s = campur_kolom(s)
        s = tambah_kunci(s, k)

    # Ronde terakhir: tanpa campur_kolom
    s = geser_baris([S_BOX[b] for b in s])
    return bytes(tambah_kunci(s, kr[-1]))


def dekripsi_blok(blok: bytes, kunci: bytes) -> bytes:
    kr = ekspansi_kunci(kunci)
    s = tambah_kunci(list(blok), kr[-1])

    for k in reversed(kr[1:-1]):
        s = [S_BALIK[b] for b in geser_baris(s, -1)]
        s = tambah_kunci(s, k)
        s = campur_kolom(s, (14, 11, 13, 9))

    s = [S_BALIK[b] for b in geser_baris(s, -1)]
    return bytes(tambah_kunci(s, kr[0]))
# --8<-- [end:blok]


# --8<-- [start:utama]
if __name__ == "__main__":
    kunci = bytes(range(16))  # 00 01 02 ... 0f
    blok = bytes.fromhex("00112233445566778899aabbccddeeff")

    sandi = enkripsi_blok(blok, kunci)

    print("Plaintext :", blok.hex())
    print("Ciphertext:", sandi.hex())
    print("Dekripsi  :", dekripsi_blok(sandi, kunci).hex())
# --8<-- [end:utama]
