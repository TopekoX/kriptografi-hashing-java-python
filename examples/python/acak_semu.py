# Hanya untuk memahami cara kerja. JANGAN dipakai untuk membuat kunci.


# --8<-- [start:tengah]
def kuadrat_tengah(seed: int, banyak: int) -> list[int]:
    hasil = []
    nilai = seed

    for _ in range(banyak):
        kuadrat = str(nilai * nilai).zfill(8)  # selalu 8 digit
        nilai = int(kuadrat[2:6])  # ambil 4 digit di tengah
        hasil.append(nilai)

    return hasil
# --8<-- [end:tengah]


# --8<-- [start:lcg]
def lcg(seed: int, a: int, c: int, m: int, banyak: int) -> list[int]:
    hasil = []
    x = seed

    for _ in range(banyak):
        x = (a * x + c) % m  # nilai baru dihitung dari nilai sebelumnya
        hasil.append(x)

    return hasil
# --8<-- [end:lcg]


# --8<-- [start:utama]
if __name__ == "__main__":
    print("Kuadrat tengah     :", kuadrat_tengah(1234, 8))
    print("Seed yang macet    :", kuadrat_tengah(3792, 5))
    print("LCG periode pendek :", lcg(seed=1, a=3, c=0, m=26, banyak=9))
    print("LCG periode penuh  :", lcg(seed=1, a=27, c=7, m=26, banyak=9))
# --8<-- [end:utama]
