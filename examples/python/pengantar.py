import base64

pesan = "Halo Bob"
kunci = 42  # hanya untuk demonstrasi, jangan dipakai di aplikasi nyata


def xor(data: bytes, kunci: int) -> bytes:
    return bytes(b ^ kunci for b in data)


cipher = xor(pesan.encode("utf-8"), kunci)
hasil = xor(cipher, kunci).decode("utf-8")

print("Plaintext :", pesan)
print("Ciphertext:", base64.b64encode(cipher).decode("ascii"))
print("Dekripsi  :", hasil)
