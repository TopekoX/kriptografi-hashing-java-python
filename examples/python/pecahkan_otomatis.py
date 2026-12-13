from caesar import ALFABET, dekripsi
from detektor_bahasa import teks_indonesia


# --8<-- [start:pecahkan]
def pecahkan(ciphertext: str) -> None:
    for kunci in range(len(ALFABET)):
        hasil = dekripsi(ciphertext, kunci)

        # Hanya cetak hasil yang dikenali sebagai bahasa Indonesia
        if teks_indonesia(hasil):
            print(f"Kunci {kunci}: {hasil}")
# --8<-- [end:pecahkan]


# --8<-- [start:utama]
if __name__ == "__main__":
    pecahkan("CPBLYRKMPYDPYRKCLLDKQLULB")
# --8<-- [end:utama]
