import re
from pathlib import Path


# --8<-- [start:muat]
BERKAS_KAMUS = Path(__file__).parent.parent / "data" / "kata_indonesia.txt"


def muat_kamus(berkas: Path = BERKAS_KAMUS) -> set[str]:
    # "with" menutup berkas otomatis, juga bila terjadi error
    with open(berkas, encoding="utf-8") as f:
        return {baris.strip().upper() for baris in f if baris.strip()}


KAMUS = muat_kamus()
# --8<-- [end:muat]


# --8<-- [start:hitung]
def pisah_kata(teks: str) -> list[str]:
    # Ambil deretan huruf saja, sehingga tanda baca dan angka terbuang
    return re.findall(r"[A-Z]+", teks.upper())


def hitung_kata_dikenal(teks: str) -> int:
    cocok = 0

    for kata in pisah_kata(teks):
        if kata in KAMUS:
            cocok += 1

    return cocok
# --8<-- [end:hitung]


# --8<-- [start:klasifikasi]
AMBANG = 60  # persen


def persentase_dikenal(teks: str) -> float:
    jumlah = len(pisah_kata(teks))

    if jumlah == 0:  # hindari pembagian dengan nol
        return 0.0

    return hitung_kata_dikenal(teks) / jumlah * 100


def teks_indonesia(teks: str) -> bool:
    return persentase_dikenal(teks) >= AMBANG
# --8<-- [end:klasifikasi]


# --8<-- [start:utama]
if __name__ == "__main__":
    contoh = [
        "Saya sedang belajar kriptografi di rumah.",
        "Pesan rahasia itu harus dijaga dengan kunci.",
        "The quick brown fox jumps over the lazy dog.",
        "XQZ PLMK WRTV",
    ]

    for teks in contoh:
        persen = persentase_dikenal(teks)
        print(f"{persen:5.1f}%  {str(teks_indonesia(teks)).lower():5}  {teks}")
# --8<-- [end:utama]
