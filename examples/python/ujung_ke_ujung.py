import hashlib
import hmac

P = 2**127 - 1  # prima kecil untuk peragaan; aplikasi nyata memakai X25519
G = 3


def h(kunci: bytes, label: str) -> bytes:
    return hmac.new(kunci, label.encode(), hashlib.sha256).digest()


# --8<-- [start:sepakat]
def publik(privat: int) -> int:
    return pow(G, privat, P)


def rahasia(privat: int, publik_lawan: int) -> bytes:
    bersama = pow(publik_lawan, privat, P)
    return hashlib.sha256(bersama.to_bytes(16, "big")).digest()
# --8<-- [end:sepakat]


# --8<-- [start:putar]
def putar(rantai: bytes) -> tuple[bytes, bytes]:
    """Satu langkah roda gigi: kunci pesan dan keadaan rantai berikutnya."""
    return h(rantai, "pesan"), h(rantai, "rantai")
# --8<-- [end:putar]


# --8<-- [start:kunci]
def _aliran(kunci: bytes, panjang: int) -> bytes:
    hasil, i = b"", 0
    while len(hasil) < panjang:
        hasil += h(kunci, f"aliran{i}")
        i += 1
    return hasil[:panjang]


def kunci_pesan(kunci: bytes, teks: str) -> bytes:
    """Cipher mainan: XOR aliran + MAC. Pakai AES-GCM di aplikasi nyata."""
    data = teks.encode()
    sandi = bytes(a ^ b for a, b in zip(data, _aliran(kunci, len(data))))
    return sandi + hmac.new(kunci, sandi, hashlib.sha256).digest()


def buka_pesan(kunci: bytes, paket: bytes):
    sandi, cap = paket[:-32], paket[-32:]
    if not hmac.compare_digest(cap, hmac.new(kunci, sandi, hashlib.sha256).digest()):
        return None
    return bytes(a ^ b for a, b in zip(sandi, _aliran(kunci, len(sandi)))).decode()
# --8<-- [end:kunci]


# --8<-- [start:aman]
def nomor_aman(a: int, b: int) -> str:
    """Angka yang dicocokkan kedua orang lewat jalur lain."""
    data = b"".join(x.to_bytes(16, "big") for x in sorted((a, b)))
    angka = int.from_bytes(hashlib.sha256(data).digest()[:8], "big") % 10**10
    s = str(angka).zfill(10)
    return s[:5] + " " + s[5:]
# --8<-- [end:aman]


# --8<-- [start:utama]
if __name__ == "__main__":
    a, b = 123456789012345, 987654321098765  # tetap agar hasilnya bisa dicocokkan
    A, B = publik(a), publik(b)
    ani = rahasia(a, B)
    budi = rahasia(b, A)
    print("Rahasia sama   :", ani == budi)
    print("Nomor aman     :", nomor_aman(A, B))

    kunci = []
    for teks in ["Halo Budi", "Halo Budi", "Besok jadi?"]:
        k_ani, ani = putar(ani)
        k_budi, budi = putar(budi)
        paket = kunci_pesan(k_ani, teks)
        kunci.append(k_ani)
        print(f"Server melihat {paket[:-32].hex()[:16]}  Budi membaca: {buka_pesan(k_budi, paket)}")

    print("Kunci berbeda  :", len(set(kunci)) == 3)
    rusak = bytes([paket[0] ^ 1]) + paket[1:]
    print("Paket diubah   :", buka_pesan(k_budi, rusak))

    c = 555555555555  # server yang menyelipkan kuncinya sendiri
    print("Nomor disusupi :", nomor_aman(A, publik(c)))
# --8<-- [end:utama]
