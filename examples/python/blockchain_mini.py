import hashlib

NOL = "0" * 64


# --8<-- [start:blok]
def hash_blok(nomor, data, sebelumnya, nonce) -> str:
    isi = f"{nomor}|{data}|{sebelumnya}|{nonce}"
    return hashlib.sha256(isi.encode()).hexdigest()


def tambang(nomor, data, sebelumnya, sulit=4):
    """Cari nonce sampai hash diawali `sulit` angka nol."""
    nonce = 0
    while True:
        h = hash_blok(nomor, data, sebelumnya, nonce)
        if h.startswith("0" * sulit):
            return {"nomor": nomor, "data": data, "sebelumnya": sebelumnya,
                    "nonce": nonce, "hash": h}
        nonce += 1
# --8<-- [end:blok]


# --8<-- [start:periksa]
def periksa(rantai, sulit=4) -> bool:
    sebelumnya = NOL
    for b in rantai:
        h = hash_blok(b["nomor"], b["data"], b["sebelumnya"], b["nonce"])
        if (h != b["hash"] or b["sebelumnya"] != sebelumnya
                or not h.startswith("0" * sulit)):
            return False
        sebelumnya = h
    return True
# --8<-- [end:periksa]


# --8<-- [start:utama]
if __name__ == "__main__":
    rantai, sebelumnya = [], NOL
    for i, data in enumerate(["Awal", "Ani -> Budi 5", "Budi -> Cici 2"]):
        blok = tambang(i, data, sebelumnya)
        rantai.append(blok)
        sebelumnya = blok["hash"]
        print(f"Blok {i}: nonce={blok['nonce']:<7} hash={blok['hash'][:20]}...")

    print("Rantai sah          :", periksa(rantai))
    rantai[1]["data"] = "Ani -> Budi 500"
    print("Setelah data diubah :", periksa(rantai))
    rantai[1] = tambang(1, rantai[1]["data"], rantai[0]["hash"])
    print("Blok 1 ditambang ulang:", periksa(rantai))
# --8<-- [end:utama]
