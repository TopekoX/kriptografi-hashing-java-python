from dataclasses import dataclass, replace

from rsa_dasar import buat_kunci
from tanda_tangan import tanda_tangani, verifikasi


# --8<-- [start:sertifikat]
@dataclass(frozen=True)
class Sertifikat:
    subjek: str
    publik: tuple
    penerbit: str
    sampai: int        # berlaku sampai tahun ini
    ca: bool           # boleh menerbitkan sertifikat?
    ttd: bytes = b""

    def isi(self) -> bytes:
        """Bagian yang ditandatangani: semua kecuali tanda tangannya."""
        e, n = self.publik
        return f"{self.subjek}|{self.penerbit}|{self.sampai}|{self.ca}|{e}|{n}".encode()


def terbitkan(subjek, publik, penerbit, kunci_penerbit, sampai, ca=False):
    s = Sertifikat(subjek, publik, penerbit, sampai, ca)
    return replace(s, ttd=tanda_tangani(s.isi(), kunci_penerbit))
# --8<-- [end:sertifikat]


# --8<-- [start:periksa]
def periksa(rantai, akar_dipercaya, nama: str, tahun: int) -> str:
    """rantai: [server, menengah..., akar]"""
    if rantai[0].subjek != nama:
        return "DITOLAK: nama tidak cocok"
    for i, s in enumerate(rantai):
        atas = rantai[min(i + 1, len(rantai) - 1)]  # akar menandatangani diri
        if tahun > s.sampai:
            return "DITOLAK: kedaluwarsa"
        if s.penerbit != atas.subjek or not atas.ca:
            return "DITOLAK: penerbit bukan CA yang sah"
        if not verifikasi(s.isi(), s.ttd, atas.publik):
            return "DITOLAK: tanda tangan salah"
    if rantai[-1].publik not in akar_dipercaya:
        return "DITOLAK: akar tidak dipercaya"
    return "DITERIMA"
# --8<-- [end:periksa]


# --8<-- [start:utama]
if __name__ == "__main__":
    pub_akar, priv_akar = buat_kunci(2048)
    pub_tengah, priv_tengah = buat_kunci(2048)
    pub_web, priv_web = buat_kunci(2048)
    pub_jahat, priv_jahat = buat_kunci(2048)

    akar = terbitkan("Akar", pub_akar, "Akar", priv_akar, 2040, ca=True)
    tengah = terbitkan("Menengah", pub_tengah, "Akar", priv_akar, 2032, ca=True)
    web = terbitkan("toko.contoh", pub_web, "Menengah", priv_tengah, 2027)
    percaya = [akar.publik]
    rantai = [web, tengah, akar]

    print("Sah              :", periksa(rantai, percaya, "toko.contoh", 2026))
    print("Nama lain        :", periksa(rantai, percaya, "bank.contoh", 2026))
    print("Tahun 2028       :", periksa(rantai, percaya, "toko.contoh", 2028))

    ubah = replace(web, publik=pub_jahat)
    print("Kunci ditukar    :",
          periksa([ubah, tengah, akar], percaya, "toko.contoh", 2026))

    palsu = terbitkan("bank.contoh", pub_jahat, "toko.contoh", priv_web, 2027)
    print("Diterbitkan server:",
          periksa([palsu, web, tengah, akar], percaya, "bank.contoh", 2026))

    akar_palsu = terbitkan("Akar", pub_jahat, "Akar", priv_jahat, 2040, ca=True)
    web_palsu = terbitkan("toko.contoh", pub_jahat, "Akar", priv_jahat, 2027)
    print("Akar buatan sendiri:",
          periksa([web_palsu, akar_palsu], percaya, "toko.contoh", 2026))
# --8<-- [end:utama]
