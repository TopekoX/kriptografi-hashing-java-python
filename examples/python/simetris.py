import secrets


def xor(data: bytes, kunci: bytes) -> bytes:
    # Kunci diulang jika lebih pendek daripada data
    return bytes(b ^ kunci[i % len(kunci)] for i, b in enumerate(data))


pesan = "Transfer Rp50.000 ke Bob".encode("utf-8")
kunci = secrets.token_bytes(16)  # 16 byte acak = 128 bit

cipher = xor(pesan, kunci)  # enkripsi
asli = xor(cipher, kunci)  # dekripsi dengan kunci yang SAMA
salah = xor(cipher, secrets.token_bytes(16))  # kunci lain

print("Kunci         :", kunci.hex())
print("Ciphertext    :", cipher.hex())
print("Kunci benar   :", asli.decode("utf-8"))
print("Kunci salah   :", salah.hex())
