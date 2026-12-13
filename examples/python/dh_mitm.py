import hashlib
import hmac

P, G = 10_000_019, 6


def sandi(data: bytes, kunci: int) -> bytes:
    """Cipher mainan (XOR, maks. 32 byte). Hanya untuk simulasi."""
    aliran = hashlib.sha256(str(kunci).encode()).digest()
    return bytes(d ^ k for d, k in zip(data, aliran))


# --8<-- [start:serang]
def simulasi() -> None:
    a, b = 1111, 2222  # rahasia Alice dan Bob
    z, w = 3333, 4444  # rahasia Mallory
    A, B = pow(G, a, P), pow(G, b, P)

    # Mallory menahan A dan B, lalu mengirim nilainya sendiri
    palsu_ke_bob, palsu_ke_alice = pow(G, z, P), pow(G, w, P)

    kunci_alice = pow(palsu_ke_alice, a, P)
    kunci_bob = pow(palsu_ke_bob, b, P)
    mallory_alice, mallory_bob = pow(A, w, P), pow(B, z, P)

    print("Alice & Mallory berbagi kunci:", kunci_alice == mallory_alice)
    print("Bob & Mallory berbagi kunci  :", kunci_bob == mallory_bob)

    terkirim = sandi(b"Transfer 100 ke Bob", kunci_alice)
    dibaca = sandi(terkirim, mallory_alice)
    diteruskan = sandi(b"Transfer 900 ke Mallory", mallory_bob)

    print("Mallory membaca :", dibaca.decode())
    print("Bob menerima    :", sandi(diteruskan, kunci_bob).decode())
# --8<-- [end:serang]


# --8<-- [start:cek]
def cap_hash(nilai: int) -> bytes:
    return hashlib.sha256(str(nilai).encode()).digest()


def cap_hmac(nilai: int, kunci_lama: bytes) -> bytes:
    return hmac.new(kunci_lama, str(nilai).encode(), hashlib.sha256).digest()


def uji_pencegahan() -> None:
    palsu = pow(G, 3333, P)  # nilai publik milik Mallory

    # Hash saja: Mallory menghitung sendiri hash untuk nilai palsunya
    cap = cap_hash(palsu)
    print("Hash   -> nilai palsu diterima:", cap == cap_hash(palsu))

    # HMAC: butuh kunci yang hanya dimiliki Alice dan Bob
    kunci_lama = b"sudah dibagi sebelumnya"
    cap = cap_hmac(palsu, b"tebakan Mallory")
    print("HMAC   -> nilai palsu diterima:",
          hmac.compare_digest(cap, cap_hmac(palsu, kunci_lama)))
# --8<-- [end:cek]


# --8<-- [start:utama]
if __name__ == "__main__":
    simulasi()
    print()
    uji_pencegahan()
# --8<-- [end:utama]
