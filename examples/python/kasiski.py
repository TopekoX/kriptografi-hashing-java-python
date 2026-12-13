import math
import re
from itertools import product
from pathlib import Path

from detektor_bahasa import persentase_dikenal
from vigenere import ALFABET, dekripsi, enkripsi


# --8<-- [start:jarak]
def cari_jarak(ciphertext: str, panjang: int = 3) -> list[int]:
    """Jarak antara potongan teks yang muncul berulang."""
    terakhir = {}  # potongan -> posisi terakhir terlihat
    jarak = []

    for i in range(len(ciphertext) - panjang + 1):
        potongan = ciphertext[i : i + panjang]

        if potongan in terakhir:
            jarak.append(i - terakhir[potongan])

        terakhir[potongan] = i

    return jarak
# --8<-- [end:jarak]


# --8<-- [start:panjang]
def tebak_panjang_kunci(jarak: list[int], maksimum: int = 10) -> int:
    skor = {}

    for n in range(2, maksimum + 1):
        habis_dibagi = sum(1 for d in jarak if d % n == 0)
        # Jarak acak pun habis dibagi n dengan peluang 1/n,
        # jadi yang dinilai adalah kelebihannya dari kebetulan
        skor[n] = habis_dibagi - len(jarak) / n

    return max(skor, key=skor.get)
# --8<-- [end:panjang]


# --8<-- [start:profil]
BERKAS_ACUAN = Path(__file__).parent.parent / "data" / "teks_acuan.txt"


def buat_profil() -> dict[str, float]:
    """Nilai kewajaran tiap karakter, dipelajari dari teks acuan."""
    teks = BERKAS_ACUAN.read_text(encoding="utf-8").upper()
    teks = " ".join(re.findall(r"[A-Z]+", teks))

    # +1 agar huruf yang tidak pernah muncul tidak bernilai nol
    total = len(teks) + len(ALFABET)
    return {h: math.log((teks.count(h) + 1) / total) for h in ALFABET}
# --8<-- [end:profil]


# --8<-- [start:subkunci]
def kandidat_subkunci(kelompok: str, profil: dict, banyak: int = 2) -> list[str]:
    """Huruf kunci yang membuat kelompok ini paling mirip bahasa acuan."""

    def nilai(huruf_kunci: str) -> float:
        # Satu kelompok = satu Caesar cipher
        hasil = dekripsi(kelompok, huruf_kunci)
        return sum(profil[h] for h in hasil)

    return sorted(ALFABET, key=nilai, reverse=True)[:banyak]
# --8<-- [end:subkunci]


# --8<-- [start:pecahkan]
def pecahkan(ciphertext: str) -> str:
    n = tebak_panjang_kunci(cari_jarak(ciphertext))
    profil = buat_profil()

    # ciphertext[i::n] = karakter ke-i, i+n, i+2n, dan seterusnya
    kandidat = [kandidat_subkunci(ciphertext[i::n], profil) for i in range(n)]

    print("Perkiraan panjang kunci:", n)
    for i, huruf in enumerate(kandidat, start=1):
        print(f"Kandidat huruf ke-{i}: {' '.join(huruf)}")

    # Brute force hanya pada kombinasi kandidat
    semua = ["".join(k) for k in product(*kandidat)]
    print("Kombinasi yang dicoba:", len(semua))

    return max(semua, key=lambda k: persentase_dikenal(dekripsi(ciphertext, k)))
# --8<-- [end:pecahkan]


# --8<-- [start:utama]
PESAN = (
    "KEAMANAN DATA ADALAH HAL YANG SANGAT PENTING DALAM DUNIA DIGITAL "
    "SETIAP PESAN YANG KITA KIRIM MELALUI JARINGAN BISA SAJA DIBACA OLEH "
    "ORANG LAIN KARENA ITU PESAN YANG PENTING HARUS DIUBAH MENJADI SANDI "
    "DENGAN SEBUAH KUNCI RAHASIA PENERIMA YANG MEMILIKI KUNCI YANG SAMA "
    "DAPAT MEMBACA PESAN ITU KEMBALI SEDANGKAN ORANG LAIN HANYA MELIHAT "
    "DERETAN HURUF YANG TIDAK BERMAKNA DENGAN BEGITU RAHASIA KITA TETAP "
    "TERJAGA SELAMA KUNCI TERSEBUT TIDAK JATUH KE TANGAN YANG SALAH"
)

if __name__ == "__main__":
    ciphertext = enkripsi(PESAN, "KUNCI")  # penyerang tidak tahu kuncinya

    kunci = pecahkan(ciphertext)
    print("Kunci ditemukan:", kunci)
    print(dekripsi(ciphertext, kunci)[:64])
# --8<-- [end:utama]
