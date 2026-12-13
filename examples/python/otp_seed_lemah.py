import random

from detektor_bahasa import teks_indonesia
from otp import ALFABET, dekripsi, enkripsi


# --8<-- [start:kunci]
def kunci_dari_seed(seed: int, panjang: int) -> list[int]:
    # SALAH: kunci dari PRNG biasa ditentukan seluruhnya oleh seed
    acak = random.Random(seed)
    return [acak.randrange(len(ALFABET)) for _ in range(panjang)]
# --8<-- [end:kunci]


# --8<-- [start:serang]
def cari_seed(ciphertext: str, batas: int = 10_000) -> None:
    for seed in range(batas):
        hasil = dekripsi(ciphertext, kunci_dari_seed(seed, len(ciphertext)))

        if teks_indonesia(hasil):
            print(f"Seed {seed}: {hasil}")
# --8<-- [end:serang]


# --8<-- [start:utama]
if __name__ == "__main__":
    pesan = "PESAN RAHASIA HARUS DIJAGA DENGAN KUNCI"
    sandi = enkripsi(pesan, kunci_dari_seed(4271, len(pesan)))

    print("Ciphertext:", sandi)
    cari_seed(sandi)
# --8<-- [end:utama]
