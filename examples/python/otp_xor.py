import secrets


# --8<-- [start:xor]
def xor(data: bytes, kunci: bytes) -> bytes:
    if len(kunci) != len(data):
        raise ValueError("Panjang kunci harus sama dengan panjang data")

    return bytes(d ^ k for d, k in zip(data, kunci))
# --8<-- [end:xor]


def biner(data: bytes) -> str:
    return " ".join(f"{b:08b}" for b in data)


# --8<-- [start:utama]
if __name__ == "__main__":
    pesan = b"HALO"
    kunci = secrets.token_bytes(len(pesan))  # acak, sepanjang pesan

    sandi = xor(pesan, kunci)  # enkripsi
    asli = xor(sandi, kunci)  # dekripsi: operasi yang sama

    print("Pesan   :", biner(pesan))
    print("Kunci   :", biner(kunci))
    print("Sandi   :", biner(sandi))
    print("Dekripsi:", biner(asli), "=", asli.decode("ascii"))
# --8<-- [end:utama]
