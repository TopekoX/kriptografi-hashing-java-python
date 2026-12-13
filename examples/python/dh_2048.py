import hashlib

from dh_parameter import G, P
from diffie_hellman import kunci_publik, kunci_rahasia, rahasia_bersama


# --8<-- [start:kunci_aes]
def turunkan_kunci_aes(rahasia: int) -> bytes:
    """Hash rahasia bersama menjadi kunci 256 bit."""
    panjang = (P.bit_length() + 7) // 8
    return hashlib.sha256(rahasia.to_bytes(panjang, "big")).digest()
# --8<-- [end:kunci_aes]


# --8<-- [start:utama]
if __name__ == "__main__":
    a, b = kunci_rahasia(P), kunci_rahasia(P)
    A, B = kunci_publik(G, a, P), kunci_publik(G, b, P)

    kunci_alice = turunkan_kunci_aes(rahasia_bersama(B, a, P))
    kunci_bob = turunkan_kunci_aes(rahasia_bersama(A, b, P))

    print("Panjang prima :", P.bit_length(), "bit")
    print("Kunci Alice   :", kunci_alice.hex())
    print("Kunci Bob     :", kunci_bob.hex())
    print("Sama          :", kunci_alice == kunci_bob)
# --8<-- [end:utama]
