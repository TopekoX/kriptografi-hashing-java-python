from caesar import ALFABET, dekripsi


# --8<-- [start:pecahkan]
def pecahkan(ciphertext: str) -> None:
    # Ruang kunci hanya sebesar alfabet, jadi coba semuanya
    for kunci in range(len(ALFABET)):
        print(f"Kunci {kunci:2}: {dekripsi(ciphertext, kunci)}")
# --8<-- [end:pecahkan]


# --8<-- [start:utama]
if __name__ == "__main__":
    pecahkan("CPBLYRKMPYDPYRKCLLDKQLULB")
# --8<-- [end:utama]
