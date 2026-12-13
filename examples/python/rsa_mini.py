# RSA "mini" dengan bilangan kecil, hanya untuk belajar. TIDAK AMAN.
p, q = 61, 53
n = p * q  # 3233
phi = (p - 1) * (q - 1)  # 3120
e = 17  # eksponen publik
d = pow(e, -1, phi)  # eksponen private (Python 3.8+)

m = 65  # pesan berupa angka, harus lebih kecil dari n
c = pow(m, e, n)  # enkripsi dengan public key
asli = pow(c, d, n)  # dekripsi dengan private key

print(f"Public key : (e={e}, n={n})")
print(f"Private key: (d={d}, n={n})")
print("Plaintext  :", m)
print("Ciphertext :", c)
print("Dekripsi   :", asli)
